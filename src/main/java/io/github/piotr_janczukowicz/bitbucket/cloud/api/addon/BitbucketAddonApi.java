package io.github.piotr_janczukowicz.bitbucket.cloud.api.addon;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketResourceApi;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class BitbucketAddonApi extends BitbucketResourceApi {
    private static final PathTemplate UPDATE_INSTALLED_APP = PathTemplate.of("/addon");
    private static final PathTemplate GET_CONNECT_ADDON_CLIENT_KEY = PathTemplate.of("/addon/{addon_key}/client-key");

    public BitbucketAddonApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * Update installed app ({@code PUT /addon}).
     *
     * @param payload the request body
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void updateInstalledApp(final BitbucketUpdateInstalledAppPayload payload) throws IOException {
        requireNonNull(payload, "payload");
        caller.send(caller.json(put(UPDATE_INSTALLED_APP), payload));
    }

    /**
     * Update installed app ({@code PUT /addon}).
     *
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void updateInstalledApp() throws IOException {
        caller.send(put(UPDATE_INSTALLED_APP));
    }

    /**
     * Delete installed app ({@code DELETE /addon}).
     *
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteInstalledApp() throws IOException {
        caller.send(delete(UPDATE_INSTALLED_APP));
    }

    /**
     * Get connect addon client key ({@code GET /addon/{addon_key}/client-key}).
     *
     * @param addonKey the addon key
     * @return the text of the body
     * @throws IllegalArgumentException if {@code addonKey} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public String getConnectAddonClientKey(final String addonKey) throws IOException {
        requireNotBlank(addonKey, "addonKey");
        return fetchText(get(GET_CONNECT_ADDON_CLIENT_KEY, addonKey).withHeader("Accept", "text/plain, */*;q=0.1"));
    }
}
