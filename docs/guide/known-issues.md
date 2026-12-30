# Known issues

Places where the published API description is wrong or ambiguous, and what this library does about each. Every item names the Java types it affects. A response that does not decode, or a value that surprises you and is not listed here, is worth an issue.

## `addon`

- **Where:** `BitbucketAddonApi` (`getConnectAddonClientKey()`)
  - **The API description:** Diffs, patches, pipeline logs and an app's client key are described as text, but their answers declare no content.
  - **This library:** These methods return the answer as a `String`.
  - **You see:** Read the diff, patch, log or client key as text.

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

- **Where:** `BitbucketBranchingModelSettingsDevelopment` (`name`), `BitbucketBranchingModelSettingsProduction` (`name`)
  - **The API description:** The branch name in the settings of a branching model is described as never null, while the server sends null when the setting follows the main branch.
  - **This library:** The name may be null in an answer, and an update can send it as an explicit null.
  - **You see:** To go back from a named branch to the main branch, send `OptionalNull.ofNull()` as the name together with `useMainbranch` set to true. Bitbucket Cloud refuses the change with a 400 when the name is left out.

- **Where:** `BitbucketProjectBranchingModelDevelopment` (`name`), `BitbucketProjectBranchingModelProduction` (`name`)
  - **The API description:** The branch name in the branching model of a project is described as never null, while the server sends null when the setting follows the main branch.
  - **This library:** The name may be null in an answer.
  - **You see:** Check the name for null: it means that the setting follows the main branch.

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
  - **The API description:** Diffs, patches, pipeline logs and an app's client key are described as text, but their answers declare no content.
  - **This library:** These methods return the answer as a `String`.
  - **You see:** Read the diff, patch, log or client key as text.

- **Where:** `BitbucketCommitsApi` (`getDiffBetweenCommits()`, `listDiffStatsBetweenCommits()`)
  - **The API description:** The path filter of the diff and the diffstat can be repeated in words, but is declared as one value.
  - **This library:** The filter takes a list of paths.
  - **You see:** Limit a diff to several files in one call.

- **Where:** `BitbucketCommitsApi` (`listCommits()`, `listCommitsForRevision()`, `listCommitsForRevisionWithIncludeAndExclude()`, `listCommitsWithIncludeAndExclude()`)
  - **The API description:** The commit lists are described with include, exclude and path filters, and their POST forms with a form body of include and exclude, but none is declared.
  - **This library:** The GET lists take a filter of include, exclude and path; the POST lists take the url-encoded form of include and exclude as a raw `HttpBody`.
  - **You see:** List the commits of some refs but not others, and send long ref lists in the POST form.

- **Where:** `BitbucketCreateCommitCommentPayload` (`type`), `BitbucketUpdateCommitCommentPayload` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

## `commitstatuses`

- **Where:** `BitbucketCreateBuildStatusForCommitPayload` (`type`), `BitbucketUpdateBuildStatusForCommitPayload` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

## `common`

- **Where:** `BitbucketAccount` (`type`), `BitbucketAuthor` (`type`), `BitbucketCommit` (`type`), `BitbucketCommitComment` (`type`), `BitbucketCommitStatus` (`type`), `BitbucketCommitter` (`type`), `BitbucketFileConflict` (`type`), `BitbucketGroup` (`type`), `BitbucketMergeQueue` (`type`), `BitbucketParticipant` (`type`), `BitbucketPipeline` (`type`), `BitbucketPipelineCommitTarget` (`type`), `BitbucketPipelineError` (`type`), `BitbucketPipelineRefTarget` (`type`), `BitbucketPipelineSelector` (`type`), `BitbucketPipelineStateCompleted` (`type`), `BitbucketPipelineStateCompletedError` (`type`), `BitbucketPipelineStateCompletedExpired` (`type`), `BitbucketPipelineStateCompletedFailed` (`type`), `BitbucketPipelineStateCompletedStopped` (`type`), `BitbucketPipelineStateCompletedSuccessful` (`type`), `BitbucketPipelineStateInProgress` (`type`), `BitbucketPipelineStateInProgressPaused` (`type`), `BitbucketPipelineStateInProgressRunning` (`type`), `BitbucketPipelineStatePending` (`type`), `BitbucketPipelineTriggerManual` (`type`), `BitbucketPipelineTriggerPush` (`type`), `BitbucketPipelineVariable` (`type`), `BitbucketPipelinesLinksSectionHref` (`type`), `BitbucketPipelinesPipelineLinks` (`type`), `BitbucketProject` (`type`), `BitbucketPullRequest` (`type`), `BitbucketPullRequestComment` (`type`), `BitbucketRepository` (`type`), `BitbucketSnippet` (`type`), `BitbucketSnippetComment` (`type`), `BitbucketSnippetCommit` (`type`), `BitbucketTeam` (`type`), `BitbucketUser` (`type`), `BitbucketWebhookSubscription` (`type`), `BitbucketWorkspace` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

- **Where:** `BitbucketBranch` (`type`), `BitbucketTag` (`type`)
  - **The API description:** A ref, and so a branch and a tag, is described as requiring its `type`, though the server creates a tag from a body without it.
  - **This library:** The `type` of a branch, a tag and a tag payload is optional.
  - **You see:** Create a tag from its name and target without setting its type.

- **Where:** `BitbucketCommitCommentInline` (`path`), `BitbucketPullRequestCommentInline` (`path`), `BitbucketSnippetCommentInline` (`path`)
  - **The API description:** The position of a comment in a file is described with a path that is always there, while the activity log of a pull request sends an empty position.
  - **This library:** The path of a comment's position may be absent.
  - **You see:** The activity log of a pull request with a comment on a line can be read. Check the path for null; set it when you create a comment on a file.

- **Where:** `BitbucketCommitFile` (`attributes`, `type`)
  - **The API description:** A commit file is described as requiring a `type` and as carrying one attribute, while the server sends a list of attributes.
  - **This library:** The `type` of a commit file is optional and its `attributes` are a list of `BitbucketCommitFileAttribute` values.
  - **You see:** Read every attribute of a file from the list; a file without attributes has an empty list.

- **Where:** `BitbucketPaginatedChangeset` (`values[]`)
  - **The API description:** A page of commits is described as a page of base commits, though its entries are repository commits.
  - **This library:** The page holds commits.
  - **You see:** Read each entry of a commit list as a commit, with its repository and participants.

- **Where:** `BitbucketPipelinePullRequestTarget`
  - **The API description:** A pipeline for a pull request is described in the text of the create call only: no schema declares its target.
  - **This library:** The pull request target is one of the kinds of pipeline target, with the source, the destination, their commits, the pull request and the selector.
  - **You see:** Read the pull request of a pipeline from its target, or start a pipeline for a pull request by sending the target with its type `pipeline_pullrequest_target`.

- **Where:** `BitbucketPipelineSelector` (`type`)
  - **The API description:** The type of a pipeline selector is described without `pull-requests`, though the text of the create call sends it.
  - **This library:** The selector type has a constant for `pull-requests`.
  - **You see:** Select a pipeline definition of the pull requests section with `PULL_REQUESTS`.

- **Where:** `BitbucketRef`
  - **The API description:** A ref is described as one object with a `type`, and the branch and the tag extend it without naming the `type` value of each.
  - **This library:** A ref is a union of the branch and the tag, told apart by `type`.
  - **You see:** A ref read from a page is a branch or a tag; an unknown `type` reads as the union's unknown branch.

- **Where:** `BitbucketRepository` (`workspace`)
  - **The API description:** A repository is described without its workspace, which the text of the fork operation asks for and the server sends.
  - **This library:** A repository carries its workspace.
  - **You see:** Set `workspace` with its slug when you fork a repository.

- **Where:** `BitbucketSnippet` (`files`)
  - **The API description:** A snippet is described without its files.
  - **This library:** A snippet carries its files by name, each with the links to its contents and its web page.
  - **You see:** List the files of a snippet without reading its commits.

- **Where:** `BitbucketSnippet` (`id`)
  - **The API description:** The id of a snippet is described as a non-negative integer, while its example and the path of a snippet have a text id.
  - **This library:** The id is a `String`.
  - **You see:** Pass the id of a snippet as it is to the methods that take an encoded id.

- **Where:** `BitbucketSnippetComment` (`content`, `created_on`, `deleted`, `id`, `parent`, `updated_on`, `user`)
  - **The API description:** A snippet comment is described without its text, author, dates and parent, while it has the fields of the other comments.
  - **This library:** A snippet comment is a comment, and its payloads take the comment fields.
  - **You see:** Read the text and author of a snippet comment, and set `content.raw` and `parent.id` on a new one.

- **Where:** `BitbucketWebhookSubscription` (`skip_cert_verification`)
  - **The API description:** The answer for a webhook holds `skip_cert_verification`, which the spec does not describe.
  - **This library:** `skipCertVerification` says whether Bitbucket delivers to an address whose certificate it cannot verify.
  - **You see:** Send the value that the webhook has when you update another field: Bitbucket Cloud sets it to false when an update leaves it out.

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

- **Where:** `BitbucketCreateRepositoryPipelineScheduleTarget` (`type`)
  - **The API description:** The target of a new pipeline schedule is described without its type, while the server refuses a schedule without it.
  - **This library:** The target takes its type.
  - **You see:** Set the type to `PIPELINE_REF_TARGET` when you create a schedule.

- **Where:** `BitbucketPipelineStep` (`name`)
  - **The API description:** A pipeline step is described without its name.
  - **This library:** A pipeline step carries its name.
  - **You see:** Tell the steps of a pipeline apart by name.

- **Where:** `BitbucketPipelineStepStatePending` (`stage`)
  - **The API description:** The stage of a pending step is described in the text of the resume call only: the pending state declares no such property.
  - **This library:** The pending state of a step carries its stage. The names `PAUSED` and `HALTED` have constants, and any other name reads as `UNRECOGNIZED`.
  - **You see:** A pending step can be resumed when the name of its stage is `PAUSED` or `HALTED`.

- **Where:** `BitbucketPipelinesApi` (`createRepositoryRunner()`, `createWorkspaceRunner()`, `updateRepositoryRunner()`, `updateWorkspaceRunner()`)
  - **The API description:** Creating and updating a pipelines runner declares no request body, though the runner is what the call creates or changes.
  - **This library:** The four methods take a runner payload: its name, labels and state.
  - **You see:** Pass the runner to create, or the fields of the runner to change.

- **Where:** `BitbucketPipelinesApi` (`getOidcConfiguration()`, `getOidcKeys()`)
  - **The API description:** The OpenID Connect configuration and keys of Pipelines are described as the OpenID configuration and a JSON web key set, but the answers declare no content.
  - **This library:** `getOidcConfiguration()` returns the provider metadata and `getOidcKeys()` the key set.
  - **You see:** Read the issuer and key URL from the configuration and verify tokens with the keys.

- **Where:** `BitbucketPipelinesApi` (`getPipelineContainerLog()`, `getPipelineStepLogForRepository()`)
  - **The API description:** Diffs, patches, pipeline logs and an app's client key are described as text, but their answers declare no content.
  - **This library:** These methods return the answer as a `String`.
  - **You see:** Read the diff, patch, log or client key as text.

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

- **Where:** `BitbucketCreatePullRequestPayload` (`description`), `BitbucketUpdatePullRequestPayload` (`description`)
  - **The API description:** The description of a pull request is explained in the text of the operation and missing in the schema.
  - **This library:** A pull request takes its description.
  - **You see:** Set `description` when you create or change a pull request.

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

- **Where:** `BitbucketPullRequestsApi` (`listDiffStatsForPullRequest()`, `listFileConflictsForPullRequest()`)
  - **The API description:** The changed files and the file conflicts of a pull request are described only as a redirect to the comparison of its commits.
  - **This library:** `listDiffStatsForPullRequest()` and `listFileConflictsForPullRequest()` follow the redirect and return a page of the items.
  - **You see:** Walk the changed files or the conflicts of a pull request page by page.

- **Where:** `BitbucketPullRequestsApi` (`listPullRequestComments()`)
  - **The API description:** Four lists are described with a filter expression or a sort order that they do not declare.
  - **This library:** Their filter takes `q`, `sort` or both.
  - **You see:** Filter or sort these lists on the server.

- **Where:** `BitbucketPullRequestsApi` (`listRepositoryPullRequests()`)
  - **The API description:** The pull request lists take several states, a filter expression and a sort order in words, but declare a single state only.
  - **This library:** The filter takes a list of states, `q` and `sort`.
  - **You see:** List the pull requests of several states at once, filtered and sorted by the server.

- **Where:** `BitbucketPullRequestsApi` (`mergePullRequest()`)
  - **The API description:** Merging a pull request is described as answering 202 with the address of the merge task, but the answer declares no `Location` header.
  - **This library:** `mergePullRequest()` returns the response and the merged pull request, which is absent when Bitbucket only accepted the merge.
  - **You see:** Read the address of the merge task from the `Location` header when the value is empty.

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

- **Where:** `BitbucketCreateOrUpdateAnnotationPayload` (`line`), `BitbucketReportAnnotation` (`line`)
  - **The API description:** The line of a report's annotation is described as at least 1, while the server also takes and returns 0.
  - **This library:** The line may be 0.
  - **You see:** An annotation that another tool stored with line 0 can be read. A negative line is refused.

- **Where:** `BitbucketCreateOrUpdateAnnotationPayload` (`type`), `BitbucketCreateOrUpdateReportPayload` (`type`), `BitbucketReport` (`type`), `BitbucketReportAnnotation` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

- **Where:** `BitbucketReportData` (`value`)
  - **The API description:** The value of a report data field is described as an object, while it is text, a number, a boolean or an object depending on the type of the field.
  - **This library:** The value is a union of text, a number, a boolean and a link with a text and an address.
  - **You see:** Give the value as the branch that fits the type of the field.

## `repositories`

- **Where:** `BitbucketCreateRepositoryForkPayload` (`type`), `BitbucketCreateRepositoryPayload` (`type`), `BitbucketUpdateRepositoryPayload` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

- **Where:** `BitbucketCreateRepositoryForkPayload` (`workspace`)
  - **The API description:** A repository is described without its workspace, which the text of the fork operation asks for and the server sends.
  - **This library:** A repository carries its workspace.
  - **You see:** Set `workspace` with its slug when you fork a repository.

- **Where:** `BitbucketCreateRepositoryHookPayload` (`skip_cert_verification`), `BitbucketUpdateRepositoryHookPayload` (`skip_cert_verification`)
  - **The API description:** The answer for a webhook holds `skip_cert_verification`, which the spec does not describe.
  - **This library:** `skipCertVerification` says whether Bitbucket delivers to an address whose certificate it cannot verify.
  - **You see:** Send the value that the webhook has when you update another field: Bitbucket Cloud sets it to false when an update leaves it out.

- **Where:** `BitbucketRepositoriesApi` (`createRepositoryHook()`, `updateRepositoryHook()`)
  - **The API description:** Creating and updating a webhook is described with a JSON body of the subscription's fields, but no request body is declared.
  - **This library:** The four methods take a webhook subscription payload: description, URL, active flag, secret and events.
  - **You see:** Build the webhook to create or the fields to change and pass it to the method.

- **Where:** `BitbucketRepositoriesApi` (`updateRepositorySettingsInheritance()`)
  - **The API description:** Setting whether a repository inherits its project's settings declares no request body.
  - **This library:** `updateRepositorySettingsInheritance()` takes the inheritance state the read of the same settings answers.
  - **You see:** Pass the inheritance flags of the repository's settings.

- **Where:** `BitbucketRepositoryInheritanceState` (`branching_model`, `default_merge_strategy`), `BitbucketUpdateRepositorySettingsInheritancePayload` (`branching_model`, `default_merge_strategy`)
  - **The API description:** The inheritance state is described with a `type` and an `override_settings` object, while the server reads and takes one boolean per setting and refuses other keys.
  - **This library:** The state and its update payload have `defaultMergeStrategy` and `branchingModel`.
  - **You see:** Read and set the flag of each setting as a boolean.

## `snippets`

- **Where:** `BitbucketCreateSnippetCommentPayload` (`content`, `parent`), `BitbucketUpdateSnippetCommentPayload` (`content`, `parent`)
  - **The API description:** A snippet comment is described without its text, author, dates and parent, while it has the fields of the other comments.
  - **This library:** A snippet comment is a comment, and its payloads take the comment fields.
  - **You see:** Read the text and author of a snippet comment, and set `content.raw` and `parent.id` on a new one.

- **Where:** `BitbucketCreateSnippetCommentPayload` (`type`), `BitbucketCreateSnippetForWorkspacePayload` (`type`), `BitbucketCreateSnippetPayload` (`type`), `BitbucketUpdateSnippetCommentPayload` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

- **Where:** `BitbucketSnippetsApi` (`createSnippet()`, `createSnippetForWorkspace()`)
  - **The API description:** Creating a snippet is described with a form of its title, visibility and files, but only a JSON body, which carries no files, is declared.
  - **This library:** `createSnippet()` and `createSnippetForWorkspace()` take a snippet payload sent as JSON or a multipart form.
  - **You see:** To create a snippet with files, pass a form with one `file` field per file; `title` and `is_private` are text fields.

- **Where:** `BitbucketSnippetsApi` (`getSnippetChangesBetweenVersions()`, `getSnippetPatchBetweenVersions()`)
  - **The API description:** Diffs, patches, pipeline logs and an app's client key are described as text, but their answers declare no content.
  - **This library:** These methods return the answer as a `String`.
  - **You see:** Read the diff, patch, log or client key as text.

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

- **Where:** `BitbucketCreateWorkspaceHookPayload` (`skip_cert_verification`), `BitbucketUpdateWorkspaceHookPayload` (`skip_cert_verification`)
  - **The API description:** The answer for a webhook holds `skip_cert_verification`, which the spec does not describe.
  - **This library:** `skipCertVerification` says whether Bitbucket delivers to an address whose certificate it cannot verify.
  - **You see:** Send the value that the webhook has when you update another field: Bitbucket Cloud sets it to false when an update leaves it out.

- **Where:** `BitbucketWorkspaceAccess` (`type`), `BitbucketWorkspaceBase` (`type`), `BitbucketWorkspaceMembership` (`type`)
  - **The API description:** Most resources are described as requiring a `type` field, though a request does not need to send it and some answers leave it out.
  - **This library:** The `type` field of these records is optional.
  - **You see:** Build a payload without setting its type; an answer without a type still reads.

- **Where:** `BitbucketWorkspaceMembership` (`permission`)
  - **The API description:** A workspace membership is described without the permission of the user.
  - **This library:** A workspace membership carries the permission as an enum, and any other value reads as `UNRECOGNIZED`.
  - **You see:** Read the role of a user in the workspace from the membership.

- **Where:** `BitbucketWorkspacesApi` (`createWorkspaceHook()`, `updateWorkspaceHook()`)
  - **The API description:** Creating and updating a webhook is described with a JSON body of the subscription's fields, but no request body is declared.
  - **This library:** The four methods take a webhook subscription payload: description, URL, active flag, secret and events.
  - **You see:** Build the webhook to create or the fields to change and pass it to the method.

- **Where:** `BitbucketWorkspacesApi` (`getWorkspaceSystemGpgPublicKey()`)
  - **The API description:** The answer with the system GPG public keys declares no content; Bitbucket sends a JSON object with a list of keys.
  - **This library:** `getWorkspaceSystemGpgPublicKey()` returns the keys with their fingerprint and dates.
  - **You see:** Read each key from the list; there are two during a key rotation.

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
