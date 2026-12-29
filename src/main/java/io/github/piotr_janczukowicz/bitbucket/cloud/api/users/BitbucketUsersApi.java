package io.github.piotr_janczukowicz.bitbucket.cloud.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketResourceApi;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class BitbucketUsersApi extends BitbucketResourceApi {
    private static final PathTemplate GET_CURRENT_USER = PathTemplate.of("/user");
    private static final PathTemplate GET_EMAIL_ADDRESSES_FOR_CURRENT_USER = PathTemplate.of("/user/emails");
    private static final PathTemplate GET_EMAIL_ADDRESS_FOR_CURRENT_USER = PathTemplate.of("/user/emails/{email}");
    private static final PathTemplate GET_USER = PathTemplate.of("/users/{selected_user}");

    public BitbucketUsersApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * Get current user ({@code GET /user}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketAccount getCurrentUser() throws IOException {
        return caller.fetch(get(GET_CURRENT_USER), BitbucketAccount.class);
    }

    /**
     * Get email addresses for current user ({@code GET /user/emails}).
     *
     * @return the text of the body
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public String getEmailAddressesForCurrentUser() throws IOException {
        return fetchText(get(GET_EMAIL_ADDRESSES_FOR_CURRENT_USER).withHeader("Accept", "application/json, */*;q=0.1"));
    }

    /**
     * Get email address for current user ({@code GET /user/emails/{email}}).
     *
     * @param email the email
     * @return the text of the body
     * @throws IllegalArgumentException if {@code email} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public String getEmailAddressForCurrentUser(final String email) throws IOException {
        requireNotBlank(email, "email");
        return fetchText(
                get(GET_EMAIL_ADDRESS_FOR_CURRENT_USER, email).withHeader("Accept", "application/json, */*;q=0.1"));
    }

    /**
     * Get user ({@code GET /users/{selected_user}}).
     *
     * @param selectedUser the selected user
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code selectedUser} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketAccount> getUser(final String selectedUser) throws IOException {
        requireNotBlank(selectedUser, "selectedUser");
        return caller.find(get(GET_USER, selectedUser), BitbucketAccount.class);
    }
}
