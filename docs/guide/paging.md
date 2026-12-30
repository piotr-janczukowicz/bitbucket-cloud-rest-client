# Paging

Previous: [Overview](overview.md) · Next: [Polymorphic models](polymorphic-models.md) · [Guide index](README.md)

A list operation returns a `BitbucketPage<T>`: one HTTP page of results, and the means to reach the rest. Bitbucket Cloud
puts the items in `values` and the address of the following page in `next`; the page follows that address when it is asked
for the next page, never earlier.

```java
BitbucketPage<BitbucketRepository> page = bitbucket.repositories().listRepositoriesInWorkspace("my-workspace");

List<BitbucketRepository> first = page.items();       // this HTTP page
List<BitbucketRepository> every = page.all();         // follows the next link to the end
Stream<BitbucketRepository> lazy = page.stream();     // fetches the next page when it is needed
```

`forEachPage(...)` hands each `BitbucketPage` to a consumer, and `pages()` streams the pages; `next()` steps one page at a
time and returns an empty `Optional` after the last.

```java
page.forEachPage(p -> System.out.println(p.items().size()));
```

A walk only goes forward: once `all()`, `stream()` or `forEachPage(...)` has read past a page, that page throws
`IllegalStateException` if you advance it again. `all()` is all or nothing: if a later page fails, the items already read
are discarded, so use `forEachPage(...)` to keep them. A stream reports a failed request as an `UncheckedIOException`.

## Page size

| Request | Sends |
|---|---|
| `BitbucketPageRequest.byPage()` | `pagelen` of the client's configured page size. The default of every overload without a page request |
| `BitbucketPageRequest.byPage(50)` | `pagelen=50`. Bitbucket accepts at most 100, and at most 50 for pull requests |
| `BitbucketPageRequest.none()` | no page parameter at all: the server's default size |

```java
BitbucketPage<BitbucketCommit> commits = bitbucket.commits().listCommits("my-workspace", "my-repo", BitbucketPageRequest.byPage(100));
```

The lists of pull requests (`listRepositoryPullRequests`, `listWorkspacePullRequestsForUser` and
`listPullRequestsForCommit`) take pages of at most 50 items. Their default page is no larger than that, and a page request
above it throws `IllegalArgumentException` before anything is sent.

A list that Atlassian's description gives no `pagelen` still takes a page request: the library sends `pagelen` and
follows `next` to the end. A walk always starts at the first page. To start somewhere else, set the endpoint's own `page`
query parameter in its filter where it has one; the walk then continues from that page.

`page.totalCount()` is the total the list reports in `size`, or `null` when the list has no `size` or the answer leaves it
out. Use it as a hint only.

## Limits and safety

- **Page cap.** A walk stops after 10,000 pages by default, with a `PaginationLimitExceededException`, so `all()` and an
  unbounded `stream()` read up to that many pages, one request each, and hold what they collect in memory. The
  `maxPages(n)` setting of the client's pagination configuration lowers the cap and `unlimitedPages()` removes it; use
  `stream().limit(n)` to stop early.
- **Safety.** A `next` link that leaves the API fails the walk.
- **A page is not thread-safe.** Do not share one between threads.

## Lists that are not paged

Two `POST` commit lists return one `BitbucketPaginatedChangeset` instead of a page; see the [overview](overview.md).
