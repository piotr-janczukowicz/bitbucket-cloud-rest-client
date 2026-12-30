# Polymorphic models

Previous: [Paging](paging.md) · Next: [Code search](code-search.md) · [Guide index](README.md)

Some Bitbucket objects come in several shapes that are told apart by their `type` property: a branch and a tag are both
refs, a pull request comment and a commit comment are both comments. Where the description names the shapes, the model is
a sealed interface with one record per shape and one more, `...Unknown`, for a `type` the library does not know.

| Interface | Subtypes |
|---|---|
| `BitbucketRef` | `BitbucketBranch`, `BitbucketTag`, `BitbucketRefUnknown` |
| `BitbucketComment` | `BitbucketPullRequestComment`, `BitbucketCommitComment`, `BitbucketCommentUnknown` |
| `BitbucketBaseCommit` | `BitbucketCommit`, `BitbucketSnippetCommit`, `BitbucketBaseCommitUnknown` |
| `BitbucketPipelineState` | `BitbucketPipelineStatePending`, `BitbucketPipelineStateInProgress`, `BitbucketPipelineStateCompleted`, `BitbucketPipelineStateUnknown` |

The pipeline target, the pipeline trigger, the deployment state and the merge checks of a pull request follow the same
pattern.

## One switch over the subtypes

`listRefs` reads every ref of a repository, and each item decodes into its own subtype. The interface is sealed, so a
`switch` without a default must cover every branch, and the compiler tells you when a version of the library adds one.

```java
for (BitbucketRef ref : bitbucket.refs().listRefs("my-workspace", "my-repo").all()) {
    String description = switch (ref) {
        case BitbucketBranch branch -> "branch " + branch.name();
        case BitbucketTag tag -> "tag " + tag.name();
        case BitbucketRefUnknown unknown -> "unknown " + unknown.properties().keySet();
    };
    System.out.println(description);
}
```

`listBranches` and `listTags` return pages of the one subtype.

## A type the library does not know

An object whose `type` names no subtype decodes into the `...Unknown` record instead of failing. It holds every property
of the object in `properties()`, so nothing is lost, and its `toString()` shows only the property names.

## Accounts are one record

An account can be a user, a team or an app user, and the places that hold one (an author, a reviewer, a workspace member)
read the fields they share. `BitbucketAccount` is therefore one record with the fields of every kind, all optional; check
`type()` or `kind()` when the kind matters. `getCurrentUser()` and `getUser(...)` return it too.

## Extra properties

A record that Bitbucket may extend, such as `BitbucketBranch` or `BitbucketAccount`, keeps the properties it has no field
for in `additionalProperties()`. A record that can be sent writes them back, and refuses a name that a field already
holds.
