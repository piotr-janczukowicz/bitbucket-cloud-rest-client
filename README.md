# bitbucket-cloud-rest-client

Java 21 client for the [Bitbucket Cloud REST API](https://developer.atlassian.com/cloud/bitbucket/rest/): typed models
and operations for repositories, pull requests, pipelines, commits, snippets, workspaces and the rest of API 2.0, with
pagination and rate-limit handling built in.

[![Maven Central](https://img.shields.io/maven-central/v/io.github.piotr-janczukowicz/bitbucket-cloud-rest-client)](https://central.sonatype.com/artifact/io.github.piotr-janczukowicz/bitbucket-cloud-rest-client)
![Java 21](https://img.shields.io/badge/Java-21-orange.svg)
[![License: MIT](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)
[![Build](https://github.com/piotr-janczukowicz/bitbucket-cloud-rest-client/actions/workflows/main.yml/badge.svg)](https://github.com/piotr-janczukowicz/bitbucket-cloud-rest-client/actions/workflows/main.yml)
[![Codacy Coverage](https://app.codacy.com/project/badge/Coverage/e5eb274b8e3943cca8ab036b45d3b6c0)](https://app.codacy.com/gh/piotr-janczukowicz/bitbucket-cloud-rest-client/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_coverage)
[![Codacy Badge](https://app.codacy.com/project/badge/Grade/e5eb274b8e3943cca8ab036b45d3b6c0)](https://app.codacy.com/gh/piotr-janczukowicz/bitbucket-cloud-rest-client/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_grade)

## Why this library

- **Typed.** Every area of the API has a `Bitbucket*Api` class, and every request and answer has a typed record, filter
  or payload, following the OpenAPI description that Atlassian publishes.
- **Safe when Bitbucket adds values.** An object whose `type` the library does not know decodes to an `...Unknown` branch
  instead of throwing, and a record that Bitbucket may extend keeps the properties it has no field for.
- **The boring parts are handled.** Lists follow Bitbucket's `next` links, rate limits are waited out by the transport,
  responses are immutable, and an unsuccessful status becomes a typed exception.
- **An escape hatch.** A generic API sends any call the typed ones do not cover, through the same client.
- **Small on purpose.** Synchronous REST only: no async API, no Data Center.

## Install

**Requirements:** Java 21. The library is a Java module, `io.github.piotr_janczukowicz.bitbucketcloudrestclient`, and
also works on the class path.

```xml
<dependency>
    <groupId>io.github.piotr-janczukowicz</groupId>
    <artifactId>bitbucket-cloud-rest-client</artifactId>
    <version>LATEST_VERSION</version>
</dependency>
```

Replace `LATEST_VERSION` with the newest entry on the
[releases page](https://github.com/piotr-janczukowicz/bitbucket-cloud-rest-client/releases). The library is new and not
yet proven in production; see the [Disclaimer](#disclaimer) before relying on it.

## Quick start

```java
try (BitbucketClient client = BitbucketClients.create(
        BitbucketAuthenticationProviders.accessToken(System.getenv("BITBUCKET_TOKEN")), "my-app/1.0")) {
    Bitbucket bitbucket = Bitbucket.of(client);

    for (BitbucketRepository repository : bitbucket.repositories().listRepositoriesInWorkspace("my-workspace").all()) {
        System.out.println(repository.fullName());
    }
}
```

`BitbucketClients`, `BitbucketAuthenticationProviders` and `BitbucketClient` come from the
[bitbucket-client](https://github.com/piotr-janczukowicz/bitbucket-client) transport, which this library depends on. Its
user guide covers authentication, configuration, rate limits and exceptions.

## Usage

A resource is reached through the `Bitbucket` facade: every area of the API is one accessor, such as
`bitbucket.pullRequests()` or `bitbucket.pipelines()`. The Javadoc of each method names the HTTP request it sends.
Request bodies are `...Payload` records and query filters are `...Filter` records; both have a `...Builder`, and a
filter has `empty()`. A lookup of one resource returns an `Optional` (a 404 is an empty result), and a list returns a
`BitbucketPage`. Workspace, repository slug and the other path variables are plain strings; a blank one throws
`IllegalArgumentException` before anything is sent.

```java
BitbucketListRepositoriesInWorkspaceFilter filter = BitbucketListRepositoriesInWorkspaceFilterBuilder.builder()
        .q("name ~ \"api\"")
        .sort("-updated_on")
        .build();
BitbucketPage<BitbucketRepository> page =
        bitbucket.repositories().listRepositoriesInWorkspace("my-workspace", filter, BitbucketPageRequest.byPage(50));
```

**Client lifecycle.** Create one `BitbucketClient` per credential: it owns the transport and the rate-limit state.
`Bitbucket.of(client)` gives every resource, created on first use. `client.close()` closes the transport. Clients and
resources are thread-safe; a `BitbucketPage` is not.

## Paging

A list returns a `BitbucketPage<T>`: one HTTP page, and the means to reach the rest.

```java
BitbucketPage<BitbucketRepository> page = bitbucket.repositories().listRepositoriesInWorkspace("my-workspace");

List<BitbucketRepository> first = page.items();       // this HTTP page
List<BitbucketRepository> every = page.all();         // follows the next link to the end
Stream<BitbucketRepository> lazy = page.stream();     // fetches the next page when it is needed
```

`BitbucketPageRequest.byPage(n)` asks for pages of `n` items (Bitbucket accepts at most 100, and at most 50 for pull
requests). A list that does not declare a page size still gets it, and the walk follows `next` to the end. The [paging
chapter](docs/guide/paging.md) has the rest.

## Bitbucket Cloud only

This library talks to Bitbucket Cloud. Bitbucket Data Center has a different API, and a client configured for it is
refused: `Bitbucket.of(client)` returns the facade, and its first accessor throws `IllegalArgumentException` before any
request is sent. The same goes for `new BitbucketGenericApi(caller)`. `BitbucketClients.create` picks the flavor from the
host, so the default `https://api.bitbucket.org/2.0/` is Cloud.

## User guide

The [user guide](docs/guide/README.md) has a chapter for each topic below.

| Topic | In short |
|---|---|
| [Overview](docs/guide/overview.md) | How the facade, names, filters, payloads and answers fit together, and what is not covered |
| [Paging](docs/guide/paging.md) | A `BitbucketPage` per HTTP page; `all()`, `stream()` and `forEachPage(...)`; page sizes |
| [Polymorphic models](docs/guide/polymorphic-models.md) | Branches and tags, pipeline states, comments: one `switch` over the subtypes, and the `...Unknown` branch |
| [Code search](docs/guide/code-search.md) | `searchCode`: the payload, the answer and the cursor |
| [Generic API](docs/guide/generic-api.md) | Any call the typed APIs do not cover, and the `fields` parameter |
| [Known issues](docs/guide/known-issues.md) | Where Atlassian's API description is wrong or ambiguous, what this library does about it and what you see |

## Limitations

- **Six reads return JSON text.** Atlassian's description names no field in the answers of the downloads list, the three
  pipeline test report reads and the two email reads, so these methods return the body as a `String`. The
  [overview](docs/guide/overview.md) names them.
- **Two commit lists are not paged.** The `POST` forms `listCommitsWithIncludeAndExclude` and
  `listCommitsForRevisionWithIncludeAndExclude` take a raw form body and return one `BitbucketPaginatedChangeset`. The
  `GET` forms `listCommits` and `listCommitsForRevision` take `include`, `exclude` and `path` and page normally.
- **Partial answers.** Sending the `fields` query parameter through the generic API gives answers with properties left
  out; a required number or flag that is left out reads `0` or `false`, and a required text or object that is left out
  fails the decode.
- **Memory.** A response is read into memory in full, up to the transport's size limit.

## Disclaimer

This library follows the OpenAPI description that Atlassian publishes for Bitbucket Cloud, which contains mistakes; the
[known issues](docs/guide/known-issues.md) list the ones the library works around. The description carries no licence,
and the library copies none of its text.

This is an independent project. It is not affiliated with, endorsed by or sponsored by Atlassian; "Bitbucket" and
"Atlassian" are trademarks of Atlassian, used here only to say what the library talks to.

**bitbucket-cloud-rest-client is tested with unit tests against recorded and mocked responses that follow the API description Atlassian publishes. Verify the behavior of any operation you depend on before using it in production. This library is new and not yet proven in production.**

## License

[MIT](LICENSE). The API description this library follows is named in [THIRD-PARTY-NOTICES.md](THIRD-PARTY-NOTICES.md).
