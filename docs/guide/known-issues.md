# Known issues

Places where the published API description is wrong or ambiguous, and what this library does about each. Every item names the Java types it affects. A response that does not decode, or a value that surprises you and is not listed here, is worth an issue.

## `addon`

- **Where:** `BitbucketAddonApi` (`getConnectAddonClientKey()`)
  - **The API description:** Diffs, patches, pipeline logs, the system GPG public key and an app's client key are described as text, but their answers declare no content.
  - **This library:** These methods return the answer as a `String`.
  - **You see:** Read the diff, patch, log or key as text.

- **Where:** `BitbucketAddonApi` (`updateInstalledApp()`)
  - **The API description:** Updating an app installation is described with an optional body that holds a new descriptor or a descriptor URL, but no request body is declared.
  - **This library:** `updateInstalledApp()` takes an optional payload with the descriptor or the descriptor URL.
  - **You see:** Call it without a payload to reload the descriptor from its URL, or pass a new descriptor or descriptor URL.

## `branchingmodel`

- **Where:** `BitbucketBranchingModel` (`type`), `BitbucketBranchingModelSettings` (`type`), `BitbucketEffectiveRepoBranchingModel` (`type`), `BitbucketProjectBranchingModel` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

- **Where:** `BitbucketBranchingModelApi` (`updateBranchingModelConfigForProject()`, `updateBranchingModelConfigForRepository()`)
  - **The API description:** Updating a branching model configuration is described with a body of the development, production and branch type settings, but no request body is declared.
  - **This library:** Both methods take a branching model settings payload; the settings left out stay unchanged.
  - **You see:** Pass only the parts of the branching model to change.

## `branchrestrictions`

- **Where:** `BitbucketBranchRestriction` (`type`), `BitbucketCreateBranchRestrictionRulePayload` (`type`), `BitbucketUpdateBranchRestrictionRulePayload` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

## `commits`

- **Where:** `BitbucketCommitsApi` (`createCommitComment()`, `updateCommitComment()`)
  - **The API description:** Creating and updating a commit comment are described without an answer body, and the update with a 201 answer, while the server sends the new comment back and answers the update with 200.
  - **This library:** `createCommitComment()` and `updateCommitComment()` return the commit comment.
  - **You see:** Take the id of a new comment from what the create returns instead of searching the comment list.

- **Where:** `BitbucketCommitsApi` (`getDiffBetweenCommits()`, `getPatchBetweenCommits()`)
  - **The API description:** Diffs, patches, pipeline logs, the system GPG public key and an app's client key are described as text, but their answers declare no content.
  - **This library:** These methods return the answer as a `String`.
  - **You see:** Read the diff, patch, log or key as text.

- **Where:** `BitbucketCommitsApi` (`getDiffBetweenCommits()`, `listDiffStatsBetweenCommits()`)
  - **The API description:** The path filter of the diff and the diffstat can be repeated in words, but is declared as one value.
  - **This library:** The filter takes a list of paths.
  - **You see:** Limit a diff to several files in one call.

- **Where:** `BitbucketCommitsApi` (`listCommits()`, `listCommitsForRevision()`, `listCommitsForRevisionWithIncludeAndExclude()`, `listCommitsWithIncludeAndExclude()`)
  - **The API description:** The commit lists are described with include, exclude and path filters, and their POST forms with a form body of include and exclude, but none is declared.
  - **This library:** The GET lists take a filter of include, exclude and path; the POST lists take the url-encoded form of include and exclude as a raw `HttpBody`.
  - **You see:** List the commits of some refs but not others, and send long ref lists in the POST form.

- **Where:** `BitbucketCreateCommitCommentPayload` (`type`), `BitbucketFileConflict` (`type`), `BitbucketUpdateCommitCommentPayload` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

## `commitstatuses`

- **Where:** `BitbucketCreateBuildStatusForCommitPayload` (`type`), `BitbucketUpdateBuildStatusForCommitPayload` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

## `common`

- **Where:** `BitbucketAccount` (`type`), `BitbucketAuthor` (`type`), `BitbucketCommit` (`type`), `BitbucketCommitComment` (`type`), `BitbucketCommitStatus` (`type`), `BitbucketCommitter` (`type`), `BitbucketGroup` (`type`), `BitbucketMergeQueue` (`type`), `BitbucketParticipant` (`type`), `BitbucketPipeline` (`type`), `BitbucketPipelineCommitTarget` (`type`), `BitbucketPipelineError` (`type`), `BitbucketPipelineRefTarget` (`type`), `BitbucketPipelineSelector` (`type`), `BitbucketPipelineStateCompleted` (`type`), `BitbucketPipelineStateCompletedError` (`type`), `BitbucketPipelineStateCompletedExpired` (`type`), `BitbucketPipelineStateCompletedFailed` (`type`), `BitbucketPipelineStateCompletedStopped` (`type`), `BitbucketPipelineStateCompletedSuccessful` (`type`), `BitbucketPipelineStateInProgress` (`type`), `BitbucketPipelineStateInProgressPaused` (`type`), `BitbucketPipelineStateInProgressRunning` (`type`), `BitbucketPipelineStatePending` (`type`), `BitbucketPipelineTriggerManual` (`type`), `BitbucketPipelineTriggerPush` (`type`), `BitbucketPipelineVariable` (`type`), `BitbucketPipelinesLinksSectionHref` (`type`), `BitbucketPipelinesPipelineLinks` (`type`), `BitbucketProject` (`type`), `BitbucketPullRequest` (`type`), `BitbucketPullRequestComment` (`type`), `BitbucketRepository` (`type`), `BitbucketSnippet` (`type`), `BitbucketSnippetCommit` (`type`), `BitbucketTeam` (`type`), `BitbucketUser` (`type`), `BitbucketWebhookSubscription` (`type`), `BitbucketWorkspace` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

- **Where:** `BitbucketBranch` (`type`), `BitbucketTag` (`type`)
  - **The API description:** A ref, and so a branch and a tag, is described as requiring its `type`, though the server creates a tag from a body without it.
  - **This library:** The `type` of a branch, a tag and a tag payload is optional.
  - **You see:** Create a tag from its name and target without setting its type.

- **Where:** `BitbucketCommitFile` (`attributes`, `type`)
  - **The API description:** A commit file is described as requiring a `type` and as carrying one attribute, while the server sends a list of attributes.
  - **This library:** The `type` of a commit file is optional and its `attributes` are a list of `BitbucketCommitFileAttribute` values.
  - **You see:** Read every attribute of a file from the list; a file without attributes has an empty list.

- **Where:** `BitbucketPaginatedChangeset` (`values[]`)
  - **The API description:** A page of commits is described as a page of base commits, though its entries are repository commits.
  - **This library:** The page holds commits.
  - **You see:** Read each entry of a commit list as a commit, with its repository and participants.

- **Where:** `BitbucketRef`
  - **The API description:** A ref is described as one object with a `type`, and the branch and the tag extend it without naming the `type` value of each.
  - **This library:** A ref is a union of the branch and the tag, told apart by `type`.
  - **You see:** A ref read from a page is a branch or a tag; an unknown `type` reads as the union's unknown branch.

- **Where:** `BitbucketSnippet` (`id`)
  - **The API description:** The id of a snippet is described as a non-negative integer, while its example and the path of a snippet have a text id.
  - **This library:** The id is a `String`.
  - **You see:** Pass the id of a snippet as it is to the methods that take an encoded id.

- **Where:** `BitbucketWebhookSubscription` (`subject`)
  - **The API description:** The subject of a webhook subscription is described as the bare base object, though it is the repository or the workspace the hook belongs to.
  - **This library:** The subject is a union of the repository and the workspace, told apart by `type`, whose values `repository` and `workspace` map to them.
  - **You see:** Read the subject as a repository or a workspace instead of a bare object.

## `deployments`

- **Where:** `BitbucketCreateEnvironmentPayload` (`environment_type`), `BitbucketDeploymentEnvironment` (`environment_type`)
  - **The API description:** A deployment environment is described with its uuid and name only, while creating one needs an environment type and the answers carry more properties.
  - **This library:** The environment and the create payload carry the environment type, the slug, the rank, the flags, the category, the lock and the restrictions.
  - **You see:** Set the environment type with its name (for example `Test`) when creating an environment: Bitbucket Cloud refuses a create without it.

- **Where:** `BitbucketCreateEnvironmentPayload` (`type`), `BitbucketDeployKey` (`type`), `BitbucketDeployment` (`type`), `BitbucketDeploymentEnvironment` (`type`), `BitbucketDeploymentRelease` (`type`), `BitbucketDeploymentStateCompleted` (`type`), `BitbucketDeploymentStateCompletedStatusFailed` (`type`), `BitbucketDeploymentStateCompletedStatusStopped` (`type`), `BitbucketDeploymentStateCompletedStatusSuccessful` (`type`), `BitbucketDeploymentStateInProgress` (`type`), `BitbucketDeploymentStateUndeployed` (`type`), `BitbucketProjectDeployKey` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

- **Where:** `BitbucketDeployKey` (`id`), `BitbucketProjectDeployKey` (`id`)
  - **The API description:** A deploy key is described without its id, while the example answers carry a number for every key.
  - **This library:** Both deploy keys have the id as a component.
  - **You see:** Read the id of a deploy key from its component; the methods that take a key id accept it as text.

- **Where:** `BitbucketDeployKey` (`last_used`), `BitbucketProjectDeployKey` (`last_used`)
  - **The API description:** The last use of a deploy key is described as never null, while the server sends null for a key that was never used.
  - **This library:** The last use may be null.
  - **You see:** Read a missing last use as null.

- **Where:** `BitbucketDeploymentsApi` (`createProjectDeployKey()`, `createRepositoryDeployKey()`, `updateRepositoryDeployKey()`)
  - **The API description:** Creating and updating a deploy key is described with a JSON body of the key and its label, but no request body is declared.
  - **This library:** The three methods take a deploy key payload with the key, its label and its comment.
  - **You see:** Pass the public key and its label to create a deploy key. Bitbucket Cloud refuses every call of `updateRepositoryDeployKey()`, so to give a key a new label, delete the key and create it again.

## `downloads`

- **Where:** `BitbucketDownloadsApi` (`createDownloadArtifact()`)
  - **The API description:** Uploading download artifacts is described as a multipart form of `files` fields, but no request body is declared.
  - **This library:** `createDownloadArtifact()` takes a multipart form.
  - **You see:** Put each file to upload in a `files` field of the form.

- **Where:** `BitbucketDownloadsApi` (`getDownloadArtifacts()`)
  - **The API description:** The downloads, the pipeline test reports and the email addresses of the current user are described in words, but their answers declare no content.
  - **This library:** These methods return the JSON body of the answer as a `String`.
  - **You see:** Parse the returned text.

## `gpg`

- **Where:** `BitbucketCreateGpgKeyPayload` (`expires_on`), `BitbucketGpgAccountKey` (`expires_on`)
  - **The API description:** The expiry of a GPG or SSH key is described as never null, while the server sends null for a key that never expires.
  - **This library:** The expiry may be null in an answer, and a key payload can send it as an explicit null.
  - **You see:** Read a missing expiry as null. Create a key that should never expire without an expiry. Bitbucket Cloud does not clear the expiry of an SSH key: an update with `OptionalNull.ofNull()` as the expiry answers 200 and keeps the date.

- **Where:** `BitbucketCreateGpgKeyPayload` (`type`), `BitbucketGpgAccountKey` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

## `mergequeues`

- **Where:** `BitbucketPaginatedMergeQueuePullRequests` (`next`), `BitbucketPaginatedMergeQueues` (`next`)
  - **The API description:** The pages of merge queues and of the pull requests in a queue declare no link to the next page, though the server sends one when more pages follow.
  - **This library:** Both pages declare `next`, which a list walk follows to the end.
  - **You see:** A list of merge queues or of queued pull requests returns every page, not the first only.

## `pipelines`

- **Where:** `BitbucketCreateDeploymentVariablePayload` (`type`), `BitbucketCreatePipelineForRepositoryPayload` (`type`), `BitbucketCreatePipelineVariableForTeamPayload` (`type`), `BitbucketCreatePipelineVariableForUserPayload` (`type`), `BitbucketCreatePipelineVariableForWorkspacePayload` (`type`), `BitbucketCreateRepositoryPipelineKnownHostPayload` (`type`), `BitbucketCreateRepositoryPipelineSchedulePayload` (`type`), `BitbucketCreateRepositoryPipelineVariablePayload` (`type`), `BitbucketDeploymentVariable` (`type`), `BitbucketPipelineBuildNumber` (`type`), `BitbucketPipelineCache` (`type`), `BitbucketPipelineKnownHost` (`type`), `BitbucketPipelineRunner` (`type`), `BitbucketPipelineRunnerOauthClient` (`type`), `BitbucketPipelineRunnerState` (`type`), `BitbucketPipelineRunnerVersion` (`type`), `BitbucketPipelineSchedule` (`type`), `BitbucketPipelineScheduleExecutionErrored` (`type`), `BitbucketPipelineScheduleExecutionExecuted` (`type`), `BitbucketPipelineSshKeyPair` (`type`), `BitbucketPipelineSshPublicKey` (`type`), `BitbucketPipelineStep` (`type`), `BitbucketPipelineStepError` (`type`), `BitbucketPipelineStepStateCompleted` (`type`), `BitbucketPipelineStepStateCompletedError` (`type`), `BitbucketPipelineStepStateCompletedExpired` (`type`), `BitbucketPipelineStepStateCompletedFailed` (`type`), `BitbucketPipelineStepStateCompletedNotRun` (`type`), `BitbucketPipelineStepStateCompletedStopped` (`type`), `BitbucketPipelineStepStateCompletedSuccessful` (`type`), `BitbucketPipelineStepStateInProgress` (`type`), `BitbucketPipelineStepStatePending` (`type`), `BitbucketPipelineStepStateReady` (`type`), `BitbucketPipelinesConfig` (`type`), `BitbucketUpdateDeploymentVariablePayload` (`type`), `BitbucketUpdatePipelineVariableForTeamPayload` (`type`), `BitbucketUpdatePipelineVariableForUserPayload` (`type`), `BitbucketUpdatePipelineVariableForWorkspacePayload` (`type`), `BitbucketUpdateRepositoryBuildNumberPayload` (`type`), `BitbucketUpdateRepositoryPipelineConfigPayload` (`type`), `BitbucketUpdateRepositoryPipelineKeyPairPayload` (`type`), `BitbucketUpdateRepositoryPipelineKnownHostPayload` (`type`), `BitbucketUpdateRepositoryPipelineSchedulePayload` (`type`), `BitbucketUpdateRepositoryPipelineVariablePayload` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

- **Where:** `BitbucketPipelinesApi` (`createRepositoryRunner()`, `createWorkspaceRunner()`, `updateRepositoryRunner()`, `updateWorkspaceRunner()`)
  - **The API description:** Creating and updating a pipelines runner declares no request body, though the runner is what the call creates or changes.
  - **This library:** The four methods take a runner payload: its name, labels and state.
  - **You see:** Pass the runner to create, or the fields of the runner to change.

- **Where:** `BitbucketPipelinesApi` (`getOidcConfiguration()`, `getOidcKeys()`)
  - **The API description:** The OpenID Connect configuration and keys of Pipelines are described as the OpenID configuration and a JSON web key set, but the answers declare no content.
  - **This library:** `getOidcConfiguration()` returns the provider metadata and `getOidcKeys()` the key set.
  - **You see:** Read the issuer and key URL from the configuration and verify tokens with the keys.

- **Where:** `BitbucketPipelinesApi` (`getPipelineContainerLog()`, `getPipelineStepLogForRepository()`)
  - **The API description:** Diffs, patches, pipeline logs, the system GPG public key and an app's client key are described as text, but their answers declare no content.
  - **This library:** These methods return the answer as a `String`.
  - **You see:** Read the diff, patch, log or key as text.

- **Where:** `BitbucketPipelinesApi` (`getPipelineTestReportTestCaseReasons()`, `getPipelineTestReportTestCases()`, `getPipelineTestReports()`)
  - **The API description:** The downloads, the pipeline test reports and the email addresses of the current user are described in words, but their answers declare no content.
  - **This library:** These methods return the JSON body of the answer as a `String`.
  - **You see:** Parse the returned text.

## `projects`

- **Where:** `BitbucketCreateProjectPayload` (`type`), `BitbucketUpdateProjectPayload` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

## `pullrequests`

- **Where:** `BitbucketCreatePullRequestCommentPayload` (`type`), `BitbucketCreatePullRequestPayload` (`type`), `BitbucketUpdatePullRequestCommentPayload` (`type`), `BitbucketUpdatePullRequestPayload` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

- **Where:** `BitbucketPullRequestCommentTask` (`creator`)
  - **The API description:** A pull request task extends a task, but each level closes its object to other properties, and the required creator is never null, while the server sends null for some tasks.
  - **This library:** The task records read and write the fields of every level of the extension. The creator of a task may be null.
  - **You see:** Read and create the tasks of a pull request and of a comment. Read a missing creator as null.

- **Where:** `BitbucketPullRequestsApi` (`getMergeTaskStatusForPullRequest()`)
  - **The API description:** The status of a merge task is described with its state, the merged pull request and the queued pull request, but the answer declares no content.
  - **This library:** `getMergeTaskStatusForPullRequest()` returns the task status with the merge result once it succeeded.
  - **You see:** Poll until the status is SUCCESS, then read the merged pull request.

- **Where:** `BitbucketPullRequestsApi` (`listActivityLogForPullRequest()`, `listRepositoryPullRequestActivityLog()`)
  - **The API description:** The activity log of pull requests is described as a paginated list of comments, updates, approvals and change requests, but the answer declares no content.
  - **This library:** Both methods return a page of activity entries.
  - **You see:** Walk the activity page by page; each entry holds the comment, update or approval it records.

- **Where:** `BitbucketPullRequestsApi` (`listCommitsOnPullRequest()`)
  - **The API description:** Listing a pull request's commits is described as a paginated list of commits, but the answer declares no content.
  - **This library:** `listCommitsOnPullRequest()` returns a page of commits.
  - **You see:** Walk the commits of the pull request page by page.

- **Where:** `BitbucketPullRequestsApi` (`listPullRequestComments()`)
  - **The API description:** Four lists are described with a filter expression or a sort order that they do not declare.
  - **This library:** Their filter takes `q`, `sort` or both.
  - **You see:** Filter or sort these lists on the server.

- **Where:** `BitbucketPullRequestsApi` (`listRepositoryPullRequests()`)
  - **The API description:** The pull request lists take several states, a filter expression and a sort order in words, but declare a single state only.
  - **This library:** The filter takes a list of states, `q` and `sort`.
  - **You see:** List the pull requests of several states at once, filtered and sorted by the server.

## `refs`

- **Where:** `BitbucketCreateTagPayload` (`type`)
  - **The API description:** A ref, and so a branch and a tag, is described as requiring its `type`, though the server creates a tag from a body without it.
  - **This library:** The `type` of a branch, a tag and a tag payload is optional.
  - **You see:** Create a tag from its name and target without setting its type.

- **Where:** `BitbucketRefsApi` (`createBranch()`)
  - **The API description:** Creating a branch is described with a JSON body of the branch name and the target hash, but no request body is declared.
  - **This library:** `createBranch()` takes a payload with the branch name and the target commit hash.
  - **You see:** Pass the new branch's name and the hash of the commit it starts at.

## `reports`

- **Where:** `BitbucketCreateOrUpdateAnnotationPayload` (`type`), `BitbucketCreateOrUpdateReportPayload` (`type`), `BitbucketReport` (`type`), `BitbucketReportAnnotation` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

## `repositories`

- **Where:** `BitbucketCreateRepositoryForkPayload` (`type`), `BitbucketCreateRepositoryPayload` (`type`), `BitbucketRepositoryInheritanceState` (`type`), `BitbucketUpdateRepositoryPayload` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

- **Where:** `BitbucketRepositoriesApi` (`createRepositoryHook()`, `updateRepositoryHook()`)
  - **The API description:** Creating and updating a webhook is described with a JSON body of the subscription's fields, but no request body is declared.
  - **This library:** The four methods take a webhook subscription payload: description, URL, active flag, secret and events.
  - **You see:** Build the webhook to create or the fields to change and pass it to the method.

- **Where:** `BitbucketRepositoriesApi` (`updateRepositorySettingsInheritance()`)
  - **The API description:** Setting whether a repository inherits its project's settings declares no request body.
  - **This library:** `updateRepositorySettingsInheritance()` takes the inheritance state the read of the same settings answers.
  - **You see:** Pass the settings the repository overrides.

## `snippets`

- **Where:** `BitbucketCreateSnippetCommentPayload` (`type`), `BitbucketCreateSnippetForWorkspacePayload` (`type`), `BitbucketCreateSnippetPayload` (`type`), `BitbucketSnippetComment` (`type`), `BitbucketUpdateSnippetCommentPayload` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

- **Where:** `BitbucketSnippetsApi` (`createSnippet()`, `createSnippetForWorkspace()`)
  - **The API description:** Creating a snippet is described with a form of its title, visibility and files, but only a JSON body, which carries no files, is declared.
  - **This library:** `createSnippet()` and `createSnippetForWorkspace()` take a snippet payload sent as JSON or a multipart form.
  - **You see:** To create a snippet with files, pass a form with one `file` field per file; `title` and `is_private` are text fields.

- **Where:** `BitbucketSnippetsApi` (`getSnippetChangesBetweenVersions()`, `getSnippetPatchBetweenVersions()`)
  - **The API description:** Diffs, patches, pipeline logs, the system GPG public key and an app's client key are described as text, but their answers declare no content.
  - **This library:** These methods return the answer as a `String`.
  - **You see:** Read the diff, patch, log or key as text.

- **Where:** `BitbucketSnippetsApi` (`getSnippetRawFileAtRevision()`)
  - **The API description:** Reading a snippet file at a revision is described as answering the file's raw contents, but the answer declares no content.
  - **This library:** `getSnippetRawFileAtRevision()` writes the file's bytes to a stream or a path.
  - **You see:** Download the file contents.

- **Where:** `BitbucketSnippetsApi` (`listSnippetComments()`)
  - **The API description:** Four lists are described with a filter expression or a sort order that they do not declare.
  - **This library:** Their filter takes `q`, `sort` or both.
  - **You see:** Filter or sort these lists on the server.

- **Where:** `BitbucketSnippetsApi` (`updatePreviousRevisionOfSnippet()`, `updateSnippet()`)
  - **The API description:** Updating a snippet is described with a JSON snippet or a form of its title, visibility and files, but no request body is declared.
  - **This library:** `updateSnippet()` and `updatePreviousRevisionOfSnippet()` take a snippet payload sent as JSON or a multipart form.
  - **You see:** Pass the fields to change. A form also changes files: a `file` field adds or replaces one, and its name in a `files` field without a `file` field deletes it.

## `source`

- **Where:** `BitbucketSourceApi` (`createCommitByUploadingFile()`)
  - **The API description:** Committing files is described as a form whose field names are repository paths and whose values are the file contents, but no request body is declared.
  - **This library:** `createCommitByUploadingFile()` takes a multipart form.
  - **You see:** Add one form field per file, named by its path in the repository.

- **Where:** `BitbucketSourceApi` (`getRawContent()`, `listDirectoryContents()`, `listRootDirectoryOfMainBranch()`)
  - **The API description:** Reading a path of a commit answers a page for a directory and the raw bytes for a file, and a `format` parameter changes both; only the page is declared.
  - **This library:** `listDirectoryContents()` reads a directory, or without a path the root, as a page and `getRawContent()` downloads a file. `format` is not a parameter of either.
  - **You see:** Pick the method by what the path is. A listing of a file fails, or fails to decode; use the generic API for `format=meta` and `format=rendered`.

## `ssh`

- **Where:** `BitbucketCreateSshKeyPayload` (`expires_on`), `BitbucketSshAccountKey` (`expires_on`), `BitbucketUpdateSshKeyPayload` (`expires_on`)
  - **The API description:** The expiry of a GPG or SSH key is described as never null, while the server sends null for a key that never expires.
  - **This library:** The expiry may be null in an answer, and a key payload can send it as an explicit null.
  - **You see:** Read a missing expiry as null. Create a key that should never expire without an expiry. Bitbucket Cloud does not clear the expiry of an SSH key: an update with `OptionalNull.ofNull()` as the expiry answers 200 and keeps the date.

- **Where:** `BitbucketCreateSshKeyPayload` (`type`), `BitbucketSshAccountKey` (`type`), `BitbucketUpdateSshKeyPayload` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

- **Where:** `BitbucketSshApi` (`createSshKey()`)
  - **The API description:** Creating an SSH key takes its expiry as a query parameter, which the server ignores; only an expiry in the body is stored.
  - **This library:** The create method takes no expiry filter; the expiry is a field of the key payload.
  - **You see:** Set the expiry with the payload's `expiresOn` when creating a key.

## `users`

- **Where:** `BitbucketUsersApi` (`getEmailAddressForCurrentUser()`, `getEmailAddressesForCurrentUser()`)
  - **The API description:** The downloads, the pipeline test reports and the email addresses of the current user are described in words, but their answers declare no content.
  - **This library:** These methods return the JSON body of the answer as a `String`.
  - **You see:** Parse the returned text.

## `workspaces`

- **Where:** `BitbucketWorkspaceAccess` (`type`), `BitbucketWorkspaceBase` (`type`), `BitbucketWorkspaceMembership` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

- **Where:** `BitbucketWorkspacesApi` (`createWorkspaceHook()`, `updateWorkspaceHook()`)
  - **The API description:** Creating and updating a webhook is described with a JSON body of the subscription's fields, but no request body is declared.
  - **This library:** The four methods take a webhook subscription payload: description, URL, active flag, secret and events.
  - **You see:** Build the webhook to create or the fields to change and pass it to the method.

- **Where:** `BitbucketWorkspacesApi` (`getWorkspaceSystemGpgPublicKey()`)
  - **The API description:** Diffs, patches, pipeline logs, the system GPG public key and an app's client key are described as text, but their answers declare no content.
  - **This library:** These methods return the answer as a `String`.
  - **You see:** Read the diff, patch, log or key as text.

- **Where:** `BitbucketWorkspacesApi` (`listUsersInWorkspace()`, `listWorkspacesForCurrentUser()`)
  - **The API description:** Four lists are described with a filter expression or a sort order that they do not declare.
  - **This library:** Their filter takes `q`, `sort` or both.
  - **You see:** Filter or sort these lists on the server.

- **Where:** `BitbucketWorkspacesApi` (`listWorkspacePullRequestsForUser()`)
  - **The API description:** The pull request lists take several states, a filter expression and a sort order in words, but declare a single state only.
  - **This library:** The filter takes a list of states, `q` and `sort`.
  - **You see:** List the pull requests of several states at once, filtered and sorted by the server.

- **Where:** `BitbucketWorkspacesApi` (`searchCode()`)
  - **The API description:** The code search of a workspace declares neither a request body nor an answer; the description lists the fields of both.
  - **This library:** `searchCode()` takes a typed search request and returns a typed result page.
  - **You see:** Build the query, filters and paging in a payload and read the matched files and chunks from the answer.
