package io.github.piotr_janczukowicz.bitbucket.cloud.api.gpg;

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

public final class BitbucketGpgApi extends BitbucketResourceApi {
    private static final String PARAM_SELECTEDUSER = "selectedUser";
    private static final PathTemplate LIST_GPG_KEYS = PathTemplate.of("/users/{selected_user}/gpg-keys");
    private static final PathTemplate GET_GPG_KEY = PathTemplate.of("/users/{selected_user}/gpg-keys/{fingerprint}");
    private static final BitbucketListSpec<BitbucketGpgAccountKey> PAGINATED_GPG_USER_KEYS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedGpgUserKeys.class),
                    BitbucketPaginatedGpgUserKeys::values,
                    BitbucketPaginatedGpgUserKeys::next,
                    BitbucketPaginatedGpgUserKeys::size);

    public BitbucketGpgApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * List gpg keys ({@code GET /users/{selected_user}/gpg-keys}).
     *
     * @param selectedUser the selected user
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code selectedUser} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketGpgAccountKey> listGpgKeys(final String selectedUser) throws IOException {
        return listGpgKeys(selectedUser, BitbucketPageRequest.byPage());
    }

    /**
     * List gpg keys ({@code GET /users/{selected_user}/gpg-keys}).
     *
     * @param selectedUser the selected user
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code selectedUser} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketGpgAccountKey> listGpgKeys(
            final String selectedUser, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        requireNonNull(request, "request");
        return list(LIST_GPG_KEYS, Map.of(), request, PAGINATED_GPG_USER_KEYS_PAGE_SPEC, selectedUser);
    }

    /**
     * Create gpg key ({@code POST /users/{selected_user}/gpg-keys}).
     *
     * @param selectedUser the selected user
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code selectedUser} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketGpgAccountKey createGpgKey(final String selectedUser, final BitbucketCreateGpgKeyPayload payload)
            throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_GPG_KEYS, selectedUser), payload), BitbucketGpgAccountKey.class);
    }

    /**
     * Create gpg key ({@code POST /users/{selected_user}/gpg-keys}).
     *
     * @param selectedUser the selected user
     * @return the resource
     * @throws IllegalArgumentException if {@code selectedUser} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketGpgAccountKey createGpgKey(final String selectedUser) throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        return caller.fetch(post(LIST_GPG_KEYS, selectedUser), BitbucketGpgAccountKey.class);
    }

    /**
     * Get gpg key ({@code GET /users/{selected_user}/gpg-keys/{fingerprint}}).
     *
     * @param selectedUser the selected user
     * @param fingerprint the fingerprint
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code selectedUser} or {@code fingerprint} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketGpgAccountKey> getGpgKey(final String selectedUser, final String fingerprint)
            throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        requireNotBlank(fingerprint, "fingerprint");
        return caller.find(get(GET_GPG_KEY, selectedUser, fingerprint), BitbucketGpgAccountKey.class);
    }

    /**
     * Delete gpg key ({@code DELETE /users/{selected_user}/gpg-keys/{fingerprint}}).
     *
     * @param selectedUser the selected user
     * @param fingerprint the fingerprint
     * @throws IllegalArgumentException if {@code selectedUser} or {@code fingerprint} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteGpgKey(final String selectedUser, final String fingerprint) throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        requireNotBlank(fingerprint, "fingerprint");
        caller.send(delete(GET_GPG_KEY, selectedUser, fingerprint));
    }
}
