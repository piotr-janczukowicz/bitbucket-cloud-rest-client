# Generic API

Previous: [Code search](code-search.md) · Next: [Known issues](known-issues.md) · [Guide index](README.md)

`bitbucket.generic()` sends a call that the typed APIs do not cover, or that you want to shape yourself. It is a last
resort: there are no models and no validation, so you own the path, the parameters and the decoding. A call goes through
the same client as the typed ones, so it gets the same retries, rate-limit waits, error mapping and credentials.

A call is a `BitbucketGenericRequest`. Its path is relative to the API root and may hold placeholders in braces, which
the path variables fill in order; each value is encoded as one segment. Building a request throws `IllegalArgumentException` when:

- the path does not start with `/`, or holds a query (`?`), a fragment (`#`), a backslash, an empty segment (`//`), a
  `.` or `..` segment (also as `%2e`), or an encoded slash or backslash (`%2f`, `%5c`);
- a header is `Authorization` or `Host`, which the client sets.

Building the `HttpHeaders` that you pass refuses a header name that is not an HTTP token, a value that holds anything but
visible ASCII, spaces and tabs, and the framing headers `Content-Length`, `Transfer-Encoding` and `Upgrade` (also as an
item of `Connection`).

```java
BitbucketGenericApi generic = bitbucket.generic();

BitbucketGenericRequest request = BitbucketGenericRequest.get("/repositories/{workspace}/{repo_slug}")
        .withPathVariables(List.of("my-workspace", "my-repo"));

Optional<String> text = generic.findText(request, "application/json");
```

`fetch(request, type)` decodes the answer into a type you give with `JsonTypes.of(...)`, `send(request)` returns the raw
response, and `findText(request, mediaType)` returns the text, or an empty `Optional` on a 404. An unsuccessful status
becomes a `BitbucketApiException`, and a transport failure an `IOException`.

`fetch`, `send` and `list` ask for `application/json` unless the request sets an `Accept` header of its own; `findText`
asks for the media type you give it. Set `Accept` for a path that answers text or a file, because a server may refuse a
request for JSON there:

```java
BitbucketGenericRequest file = BitbucketGenericRequest.get("/repositories/{workspace}/{repo_slug}/src/{commit}/{file}")
        .withPathVariables(List.of("my-workspace", "my-repo", "main", "README.md"))
        .withHeaders(HttpHeaders.of("Accept", "*/*"));
byte[] content = generic.send(file).body().bytes();
```

The record is one you declare yourself, nested in a class or at the top level:

```java
record Branch(String name) {}

Branch branch = generic.fetch(
        BitbucketGenericRequest.get("/repositories/{workspace}/{repo_slug}/refs/branches/{name}")
                .withPathVariables(List.of("my-workspace", "my-repo", "main")),
        JsonTypes.of(Branch.class));
```

A request body is an `HttpBody`, with its `Content-Type` in the headers:

```java
BitbucketGenericRequest post = BitbucketGenericRequest.post("/repositories/{workspace}/{repo_slug}/commits")
        .withPathVariables(List.of("my-workspace", "my-repo"))
        .withHeaders(HttpHeaders.of("Content-Type", "application/x-www-form-urlencoded"))
        .withBody(HttpBody.of("include=main".getBytes(StandardCharsets.UTF_8)));
HttpResponse response = generic.send(post);
```

## Lists

`list(request, page, spec)` walks a `GET` list like a typed one. The spec says which property holds the items and which
the next link. The page request sets `pagelen`, so the query may not hold it, and a page size above 100 is refused;
`BitbucketPageRequest.none()` sets none, so the query may then carry its own `pagelen`. A spec of a Data Center list is
refused.

```java
record Branches(List<Branch> values, @Nullable String next) {}

BitbucketListSpec<Branch> spec = BitbucketListSpec.cloud(JsonTypes.of(Branches.class), Branches::values, Branches::next, null);

BitbucketPage<Branch> page = generic.list(
        BitbucketGenericRequest.get("/repositories/{workspace}/{repo_slug}/refs/branches")
                .withPathVariables(List.of("my-workspace", "my-repo")),
        BitbucketPageRequest.byPage(50),
        spec);
```

## Reading what the typed API leaves out

A typed method that returns a `String` of JSON leaves the decoding to you. Send the same request through the generic API
and decode the body into a record of your own, as in the example above.

The `format` parameter of a source path has no typed method. `format=meta` answers one object that describes the file or
directory:

```java
record SourceEntry(String path, String type, @Nullable Long size) {}

SourceEntry entry = generic.fetch(
        BitbucketGenericRequest.get("/repositories/{workspace}/{repo_slug}/src/{commit}/{file}")
                .withPathVariables(List.of("my-workspace", "my-repo", "main", "README.md"))
                .withQuery(Map.of("format", List.of("meta"))),
        JsonTypes.of(SourceEntry.class));
```

Each variable is one path segment, so a path with slashes takes one placeholder per segment.

## The `fields` parameter

Bitbucket Cloud lets a caller name the properties it wants with the `fields` query parameter, and leaves the rest out.
The typed API never sends it; the generic API can:

```java
BitbucketGenericRequest slim = BitbucketGenericRequest.get("/repositories/{workspace}")
        .withPathVariables(List.of("my-workspace"))
        .withQuery(Map.of("fields", List.of("values.name,next")));
```

Decode a partial answer into a record of your own. Decoding it into a generated record is risky: a required number or
flag that is left out reads `0` or `false`, a required text or object that is left out fails the decode, and an optional
property reads `null`.
