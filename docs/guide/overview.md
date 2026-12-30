# Overview

Next: [Paging](paging.md) · [Guide index](README.md)

Bitbucket Cloud's REST API 2.0 is reached through one facade, `Bitbucket`, built over a `BitbucketClient`.

```java
Bitbucket bitbucket = Bitbucket.of(client);
Optional<BitbucketRepository> repository = bitbucket.repositories().getRepository("my-workspace", "my-repo");
```

## Areas and names

The API is split the way Atlassian groups it. Each group is one accessor of the facade and one `Bitbucket*Api` class:
`addon`, `branchingModel`, `branchRestrictions`, `commits`, `commitStatuses`, `deployments`, `downloads`, `generic`,
`gpg`, `mergeQueues`, `pipelines`, `projects`, `properties`, `pullRequests`, `refs`, `reports`, `repositories`,
`snippets`, `source`, `ssh`, `users`, `webhooks` and `workspaces`.

A method is named after what it does, verb first:

| Verb | Returns |
|---|---|
| `list...` | a `BitbucketPage` of items |
| `get...` | an `Optional` of one resource, empty on a 404 |
| `create...`, `update...` and commands such as `approve...` | the resource that Bitbucket answers with, or nothing when it answers none |
| `delete...` | nothing |

The Javadoc of a method gives the request it sends as `VERB /path`. A path variable (`workspace`, `repoSlug`, a commit
hash) is a `String`. A path that takes slashes, such as the path of a file in `getRawContent`, is sent with its slashes.

A path of a commit is a directory or a file, and each has its own method. `listDirectoryContents` pages through a
directory, or through the root of the commit when you leave the path out; `getRawContent` writes the bytes of a file to a
stream or a file:

```java
BitbucketPage<BitbucketTreeEntry> root = bitbucket.source().listDirectoryContents("my-workspace", "my-repo", "main");
Path readme = bitbucket.source().getRawContent("my-workspace", "my-repo", "main", "docs/README.md", Path.of("README.md"));
```

## Filters, payloads and answers

- A query parameter belongs to a `...Filter` record. Build one with its `...Builder` (`BitbucketListCommitsFilterBuilder`)
  or take `...Filter.empty()`. A list method has overloads that leave out the filter, the page request or both.
- A request body is a `...Payload` record, or an `HttpBody` when Bitbucket takes a form.
- An answer is an immutable record. A property that Bitbucket may leave out is `null`. Your own inputs are copied.
- A property that Bitbucket describes as a closed set of values is an enum. In an answer, a value the library does not
  know reads as the enum's `UNRECOGNIZED` constant instead of failing. An enum that only a request uses has no such
  constant and refuses an unknown value with `IllegalArgumentException`.
- Most resources carry a `type` property. On the base of most resources it is optional, so you can build a payload
  without setting it; a few records, such as `BitbucketBranch` and `BitbucketTag`, require it.

## Errors

A transport failure is an `IOException`. An unsuccessful status becomes a `BitbucketApiException` or one of its subtypes,
such as `BitbucketNotFoundException`; they are unchecked and live in `io.github.piotr_janczukowicz.bitbucket.client.exception`.
The [bitbucket-client guide](https://github.com/piotr-janczukowicz/bitbucket-client/blob/main/docs/guide/exception-handling.md)
lists them.

## What is not covered

- **Bitbucket Data Center.** A client configured for it is refused by the facade and by the generic API before any request.
- **Answers that are text.** Where the description names no field of an answer, the method returns the JSON body as a
  `String`: `getDownloadArtifacts`, `getPipelineTestReports`, `getPipelineTestReportTestCases`,
  `getPipelineTestReportTestCaseReasons`, `getEmailAddressesForCurrentUser` and `getEmailAddressForCurrentUser`. Parse it
  with your own types, or send the request through the [generic API](generic-api.md) and decode it there.
- **Metadata and rendered files.** The `format` parameter of a source path (`meta`, `rendered`) has no typed method; send
  it through the [generic API](generic-api.md).
- **Two commit lists by `POST`.** `listCommitsWithIncludeAndExclude` and `listCommitsForRevisionWithIncludeAndExclude`
  take the form body of `include` and `exclude` as a raw `HttpBody` and return one `BitbucketPaginatedChangeset`, not a
  `BitbucketPage`; read its `next` link yourself. `listCommits` and `listCommitsForRevision` take `include`, `exclude`
  and `path` in their filter and page like every other list.
- **Partial answers.** The typed API does not send the `fields` parameter. A partial answer, sent through the
  [generic API](generic-api.md), decodes into a generated record with a required number or flag left out as `0` or
  `false`, and fails when a required text or object is left out.
