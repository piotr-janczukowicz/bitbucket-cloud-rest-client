package io.github.piotr_janczukowicz.bitbucket.cloud.api.ssh;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketListSpec;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketResourceApi;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;

public final class BitbucketSshApi extends BitbucketResourceApi {
    private static final String PARAM_KEYID = "keyId";
    private static final String PARAM_SELECTEDUSER = "selectedUser";
    private static final PathTemplate LIST_SSH_KEYS = PathTemplate.of("/users/{selected_user}/ssh-keys");
    private static final PathTemplate GET_SSH_KEY = PathTemplate.of("/users/{selected_user}/ssh-keys/{key_id}");
    private static final BitbucketListSpec<BitbucketSshAccountKey> PAGINATED_SSH_USER_KEYS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedSshUserKeys.class),
                    BitbucketPaginatedSshUserKeys::values,
                    BitbucketPaginatedSshUserKeys::next,
                    BitbucketPaginatedSshUserKeys::size);

    public BitbucketSshApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * List ssh keys ({@code GET /users/{selected_user}/ssh-keys}).
     *
     * @param selectedUser the selected user
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code selectedUser} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketSshAccountKey> listSshKeys(final String selectedUser) throws IOException {
        return listSshKeys(selectedUser, BitbucketPageRequest.byPage());
    }

    /**
     * List ssh keys ({@code GET /users/{selected_user}/ssh-keys}).
     *
     * @param selectedUser the selected user
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code selectedUser} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketSshAccountKey> listSshKeys(
            final String selectedUser, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        requireNonNull(request, "request");
        return list(LIST_SSH_KEYS, Map.of(), request, PAGINATED_SSH_USER_KEYS_PAGE_SPEC, selectedUser);
    }

    /**
     * Create ssh key ({@code POST /users/{selected_user}/ssh-keys}).
     *
     * @param selectedUser the selected user
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code selectedUser} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketSshAccountKey createSshKey(final String selectedUser, final BitbucketCreateSshKeyPayload payload)
            throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_SSH_KEYS, selectedUser), payload), BitbucketSshAccountKey.class);
    }

    /**
     * Create ssh key ({@code POST /users/{selected_user}/ssh-keys}).
     *
     * @param selectedUser the selected user
     * @return the resource
     * @throws IllegalArgumentException if {@code selectedUser} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketSshAccountKey createSshKey(final String selectedUser) throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        return caller.fetch(post(LIST_SSH_KEYS, selectedUser), BitbucketSshAccountKey.class);
    }

    /**
     * Get ssh key ({@code GET /users/{selected_user}/ssh-keys/{key_id}}).
     *
     * @param selectedUser the selected user
     * @param keyId the key id
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code selectedUser} or {@code keyId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketSshAccountKey> getSshKey(final String selectedUser, final String keyId)
            throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        requireNotBlank(keyId, PARAM_KEYID);
        return caller.find(get(GET_SSH_KEY, selectedUser, keyId), BitbucketSshAccountKey.class);
    }

    /**
     * Update ssh key ({@code PUT /users/{selected_user}/ssh-keys/{key_id}}).
     *
     * @param selectedUser the selected user
     * @param keyId the key id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code selectedUser} or {@code keyId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketSshAccountKey updateSshKey(
            final String selectedUser, final String keyId, final BitbucketUpdateSshKeyPayload payload)
            throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        requireNotBlank(keyId, PARAM_KEYID);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(put(GET_SSH_KEY, selectedUser, keyId), payload), BitbucketSshAccountKey.class);
    }

    /**
     * Update ssh key ({@code PUT /users/{selected_user}/ssh-keys/{key_id}}).
     *
     * @param selectedUser the selected user
     * @param keyId the key id
     * @return the resource
     * @throws IllegalArgumentException if {@code selectedUser} or {@code keyId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketSshAccountKey updateSshKey(final String selectedUser, final String keyId) throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        requireNotBlank(keyId, PARAM_KEYID);
        return caller.fetch(put(GET_SSH_KEY, selectedUser, keyId), BitbucketSshAccountKey.class);
    }

    /**
     * Delete ssh key ({@code DELETE /users/{selected_user}/ssh-keys/{key_id}}).
     *
     * @param selectedUser the selected user
     * @param keyId the key id
     * @throws IllegalArgumentException if {@code selectedUser} or {@code keyId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteSshKey(final String selectedUser, final String keyId) throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        requireNotBlank(keyId, PARAM_KEYID);
        caller.send(delete(GET_SSH_KEY, selectedUser, keyId));
    }
}
