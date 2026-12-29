package io.github.piotr_janczukowicz.bitbucket.cloud.api.properties;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketResourceApi;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

@Deprecated
public final class BitbucketPropertiesApi extends BitbucketResourceApi {
    private static final String PARAM_APPKEY = "appKey";
    private static final String PARAM_COMMIT = "commit";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_PROPERTYNAME = "propertyName";
    private static final String PARAM_PULLREQUESTID = "pullrequestId";
    private static final String PARAM_REPOSLUG = "repoSlug";
    private static final String PARAM_SELECTEDUSER = "selectedUser";
    private static final String PARAM_WORKSPACE = "workspace";
    private static final PathTemplate GET_COMMIT_HOSTED_PROPERTY_VALUE = PathTemplate.of(
            "/repositories/{workspace}/{repo_slug}/commit/{commit}/properties/{app_key}/{property_name}");
    private static final PathTemplate GET_REPOSITORY_HOSTED_PROPERTY_VALUE =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/properties/{app_key}/{property_name}");
    private static final PathTemplate GET_PULL_REQUEST_HOSTED_PROPERTY_VALUE = PathTemplate.of(
            "/repositories/{workspace}/{repo_slug}/pullrequests/{pullrequest_id}/properties/{app_key}/{property_name}");
    private static final PathTemplate GET_USER_HOSTED_PROPERTY_VALUE =
            PathTemplate.of("/users/{selected_user}/properties/{app_key}/{property_name}");

    public BitbucketPropertiesApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * Get commit hosted property value ({@code GET
     * /repositories/{workspace}/{repo_slug}/commit/{commit}/properties/{app_key}/{property_name}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param appKey the app key
     * @param propertyName the property name
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit}, {@code appKey} or
     *     {@code propertyName} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public Optional<BitbucketApplicationProperty> getCommitHostedPropertyValue(
            final String workspace,
            final String repoSlug,
            final String commit,
            final String appKey,
            final String propertyName)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNotBlank(appKey, PARAM_APPKEY);
        requireNotBlank(propertyName, PARAM_PROPERTYNAME);
        return caller.find(
                get(GET_COMMIT_HOSTED_PROPERTY_VALUE, workspace, repoSlug, commit, appKey, propertyName),
                BitbucketApplicationProperty.class);
    }

    /**
     * Update commit hosted property value ({@code PUT
     * /repositories/{workspace}/{repo_slug}/commit/{commit}/properties/{app_key}/{property_name}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param appKey the app key
     * @param propertyName the property name
     * @param payload the request body
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit}, {@code appKey} or
     *     {@code propertyName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public void updateCommitHostedPropertyValue(
            final String workspace,
            final String repoSlug,
            final String commit,
            final String appKey,
            final String propertyName,
            final BitbucketUpdateCommitHostedPropertyValuePayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNotBlank(appKey, PARAM_APPKEY);
        requireNotBlank(propertyName, PARAM_PROPERTYNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(
                put(GET_COMMIT_HOSTED_PROPERTY_VALUE, workspace, repoSlug, commit, appKey, propertyName), payload));
    }

    /**
     * Delete commit hosted property value ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/commit/{commit}/properties/{app_key}/{property_name}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param appKey the app key
     * @param propertyName the property name
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit}, {@code appKey} or
     *     {@code propertyName} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public void deleteCommitHostedPropertyValue(
            final String workspace,
            final String repoSlug,
            final String commit,
            final String appKey,
            final String propertyName)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNotBlank(appKey, PARAM_APPKEY);
        requireNotBlank(propertyName, PARAM_PROPERTYNAME);
        caller.send(delete(GET_COMMIT_HOSTED_PROPERTY_VALUE, workspace, repoSlug, commit, appKey, propertyName));
    }

    /**
     * Get repository hosted property value ({@code GET
     * /repositories/{workspace}/{repo_slug}/properties/{app_key}/{property_name}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param appKey the app key
     * @param propertyName the property name
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code appKey} or {@code propertyName}
     *     is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public Optional<BitbucketApplicationProperty> getRepositoryHostedPropertyValue(
            final String workspace, final String repoSlug, final String appKey, final String propertyName)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(appKey, PARAM_APPKEY);
        requireNotBlank(propertyName, PARAM_PROPERTYNAME);
        return caller.find(
                get(GET_REPOSITORY_HOSTED_PROPERTY_VALUE, workspace, repoSlug, appKey, propertyName),
                BitbucketApplicationProperty.class);
    }

    /**
     * Update repository hosted property value ({@code PUT
     * /repositories/{workspace}/{repo_slug}/properties/{app_key}/{property_name}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param appKey the app key
     * @param propertyName the property name
     * @param payload the request body
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code appKey} or {@code propertyName}
     *     is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public void updateRepositoryHostedPropertyValue(
            final String workspace,
            final String repoSlug,
            final String appKey,
            final String propertyName,
            final BitbucketUpdateRepositoryHostedPropertyValuePayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(appKey, PARAM_APPKEY);
        requireNotBlank(propertyName, PARAM_PROPERTYNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(
                put(GET_REPOSITORY_HOSTED_PROPERTY_VALUE, workspace, repoSlug, appKey, propertyName), payload));
    }

    /**
     * Delete repository hosted property value ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/properties/{app_key}/{property_name}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param appKey the app key
     * @param propertyName the property name
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code appKey} or {@code propertyName}
     *     is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public void deleteRepositoryHostedPropertyValue(
            final String workspace, final String repoSlug, final String appKey, final String propertyName)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(appKey, PARAM_APPKEY);
        requireNotBlank(propertyName, PARAM_PROPERTYNAME);
        caller.send(delete(GET_REPOSITORY_HOSTED_PROPERTY_VALUE, workspace, repoSlug, appKey, propertyName));
    }

    /**
     * Get pull request hosted property value ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pullrequest_id}/properties/{app_key}/{property_name}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullrequestId the pullrequest id
     * @param appKey the app key
     * @param propertyName the property name
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code pullrequestId}, {@code appKey} or
     *     {@code propertyName} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public Optional<BitbucketApplicationProperty> getPullRequestHostedPropertyValue(
            final String workspace,
            final String repoSlug,
            final String pullrequestId,
            final String appKey,
            final String propertyName)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(pullrequestId, PARAM_PULLREQUESTID);
        requireNotBlank(appKey, PARAM_APPKEY);
        requireNotBlank(propertyName, PARAM_PROPERTYNAME);
        return caller.find(
                get(GET_PULL_REQUEST_HOSTED_PROPERTY_VALUE, workspace, repoSlug, pullrequestId, appKey, propertyName),
                BitbucketApplicationProperty.class);
    }

    /**
     * Update pull request hosted property value ({@code PUT
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pullrequest_id}/properties/{app_key}/{property_name}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullrequestId the pullrequest id
     * @param appKey the app key
     * @param propertyName the property name
     * @param payload the request body
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code pullrequestId}, {@code appKey} or
     *     {@code propertyName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public void updatePullRequestHostedPropertyValue(
            final String workspace,
            final String repoSlug,
            final String pullrequestId,
            final String appKey,
            final String propertyName,
            final BitbucketUpdatePullRequestHostedPropertyValuePayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(pullrequestId, PARAM_PULLREQUESTID);
        requireNotBlank(appKey, PARAM_APPKEY);
        requireNotBlank(propertyName, PARAM_PROPERTYNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(
                put(GET_PULL_REQUEST_HOSTED_PROPERTY_VALUE, workspace, repoSlug, pullrequestId, appKey, propertyName),
                payload));
    }

    /**
     * Delete pull request hosted property value ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pullrequest_id}/properties/{app_key}/{property_name}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullrequestId the pullrequest id
     * @param appKey the app key
     * @param propertyName the property name
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code pullrequestId}, {@code appKey} or
     *     {@code propertyName} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public void deletePullRequestHostedPropertyValue(
            final String workspace,
            final String repoSlug,
            final String pullrequestId,
            final String appKey,
            final String propertyName)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(pullrequestId, PARAM_PULLREQUESTID);
        requireNotBlank(appKey, PARAM_APPKEY);
        requireNotBlank(propertyName, PARAM_PROPERTYNAME);
        caller.send(delete(
                GET_PULL_REQUEST_HOSTED_PROPERTY_VALUE, workspace, repoSlug, pullrequestId, appKey, propertyName));
    }

    /**
     * Get user hosted property value ({@code GET /users/{selected_user}/properties/{app_key}/{property_name}}).
     *
     * @param selectedUser the selected user
     * @param appKey the app key
     * @param propertyName the property name
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code selectedUser}, {@code appKey} or {@code propertyName} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public Optional<BitbucketApplicationProperty> getUserHostedPropertyValue(
            final String selectedUser, final String appKey, final String propertyName) throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        requireNotBlank(appKey, PARAM_APPKEY);
        requireNotBlank(propertyName, PARAM_PROPERTYNAME);
        return caller.find(
                get(GET_USER_HOSTED_PROPERTY_VALUE, selectedUser, appKey, propertyName),
                BitbucketApplicationProperty.class);
    }

    /**
     * Update user hosted property value ({@code PUT /users/{selected_user}/properties/{app_key}/{property_name}}).
     *
     * @param selectedUser the selected user
     * @param appKey the app key
     * @param propertyName the property name
     * @param payload the request body
     * @throws IllegalArgumentException if {@code selectedUser}, {@code appKey} or {@code propertyName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public void updateUserHostedPropertyValue(
            final String selectedUser,
            final String appKey,
            final String propertyName,
            final BitbucketUpdateUserHostedPropertyValuePayload payload)
            throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        requireNotBlank(appKey, PARAM_APPKEY);
        requireNotBlank(propertyName, PARAM_PROPERTYNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_USER_HOSTED_PROPERTY_VALUE, selectedUser, appKey, propertyName), payload));
    }

    /**
     * Delete user hosted property value ({@code DELETE /users/{selected_user}/properties/{app_key}/{property_name}}).
     *
     * @param selectedUser the selected user
     * @param appKey the app key
     * @param propertyName the property name
     * @throws IllegalArgumentException if {@code selectedUser}, {@code appKey} or {@code propertyName} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public void deleteUserHostedPropertyValue(final String selectedUser, final String appKey, final String propertyName)
            throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        requireNotBlank(appKey, PARAM_APPKEY);
        requireNotBlank(propertyName, PARAM_PROPERTYNAME);
        caller.send(delete(GET_USER_HOSTED_PROPERTY_VALUE, selectedUser, appKey, propertyName));
    }
}
