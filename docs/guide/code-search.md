# Code search

Previous: [Polymorphic models](polymorphic-models.md) · Next: [Generic API](generic-api.md) · [Guide index](README.md)

`BitbucketWorkspacesApi.searchCode` searches the code of a workspace. It is one `POST /workspaces/{workspace}/codesearch`
call that takes a typed payload and returns a typed answer: one page of matches and the cursor for the next one. It is a
plain call, not a `BitbucketPage`, so you carry the cursor yourself.

```java
BitbucketSearchCodePayload payload =
        new BitbucketSearchCodePayload(new BitbucketSearchCodeQuery("needle", null), null, null, null);

BitbucketSearchCodeResponse response = bitbucket.workspaces().searchCode("my-workspace", payload);

for (BitbucketSearchCodeResponseMatchedFile file : response.matchedFiles()) {
    System.out.println(file.path());
}
```

Every property of the payload and of the answer is optional, so a value that is left out is `null`; check `matchedFiles()`
before you loop when an empty result is possible.

## The payload

| Component | What it holds |
|---|---|
| `query` | a `BitbucketSearchCodeQuery`: the `searchTerm` and a map of `filters` |
| `config` | a `BitbucketSearchCodeConfig`: how the search runs, such as its `searchMode` |
| `requestId` | the `id` of the previous answer when you continue a search; required whenever `pagination` is sent |
| `pagination` | a `BitbucketSearchCodePagination` holding the `nextCursor` to continue from |

## The next page

The answer's `pagination()` holds `nextCursor()` and `hasMore()`. Send the cursor back in the payload, together with
the answer's `id()` as the `requestId`, to read the next page. Keep the query the same on every page:

```java
BitbucketSearchCodeResponse next = null;
if (response.pagination() != null && Boolean.TRUE.equals(response.pagination().hasMore())) {
    BitbucketSearchCodePayload following = new BitbucketSearchCodePayload(
            payload.query(),
            payload.config(),
            response.id(),
            new BitbucketSearchCodePagination(response.pagination().nextCursor()));
    next = bitbucket.workspaces().searchCode("my-workspace", following);
}
```

Atlassian's description declares neither the body nor the answer of this operation; the library declares the fields that
the description lists. A field that a reply carries beyond them is ignored.
