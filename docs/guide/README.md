# User guide

The [README](../../README.md) is the short version: a client in a few lines. These pages are the detail behind it. The
transport itself (configuration, authentication, rate limits and errors) is described once in the
[bitbucket-client user guide](https://github.com/piotr-janczukowicz/bitbucket-client/blob/main/docs/guide/README.md),
which applies to this library too. Read these pages in order, or jump to the one you need.

| Chapter | What it covers |
|---|---|
| 1. [Overview](overview.md) | The facade, names, filters, payloads and answers, and what the typed API does not cover |
| 2. [Paging](paging.md) | `BitbucketPage`, `all()`, `stream()`, `forEachPage(...)` and page sizes |
| 3. [Polymorphic models](polymorphic-models.md) | Subtypes chosen by `type`, and the `...Unknown` branch for a type the library does not know |
| 4. [Code search](code-search.md) | `searchCode`, its payload, its answer and the cursor |
| 5. [Generic API](generic-api.md) | Calls the typed APIs do not cover, and the `fields` parameter |
| 6. [Known issues](known-issues.md) | Where Atlassian's API description is wrong or ambiguous, what this library does about it and what you see |
