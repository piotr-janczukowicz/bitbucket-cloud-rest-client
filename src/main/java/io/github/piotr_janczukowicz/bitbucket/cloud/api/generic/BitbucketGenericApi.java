package io.github.piotr_janczukowicz.bitbucket.cloud.api.generic;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketListSpec;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.http.client.HttpGenericApi;
import java.io.IOException;

/**
 * Sends calls to the Bitbucket Cloud REST API that the typed APIs do not cover, or cover incorrectly. <strong>A last
 * resort:</strong> use the typed APIs where they exist. A generic call has no models and no validation; the caller owns
 * its correctness and compatibility.
 *
 * <p>A call goes through the same client as the typed APIs, so it gets the conditional cache, retry and rate-limit
 * handling, mutation pacing, error mapping and credential renewal. The API version stays fixed by the API base of the
 * client: {@link BitbucketGenericRequest} refuses the headers that would change the credentials, and refuses paths that
 * could leave the API base.
 *
 * <p>Any request can be sent with {@code fetch} (decoded body), {@code send} (raw response) or {@code findText}; a list
 * is walked with {@code list}.
 *
 * <p>A call asks for {@code application/json} unless its request sets an {@code Accept} header; {@code findText} asks
 * for the media type it is given. The caller sets {@code Accept} for a path that answers text or a file: a server may
 * refuse a request for JSON there.
 *
 * <p>Unsuccessful statuses become {@link BitbucketApiException} or a subtype; transport failures are
 * {@link IOException}.
 */
public final class BitbucketGenericApi extends HttpGenericApi<BitbucketGenericRequest> {

    private final BitbucketCaller caller;

    /**
     * Generic resource over {@code caller}.
     *
     * @param caller executes and decodes the calls of this resource
     * @throws NullPointerException if {@code caller} is {@code null}
     * @throws IllegalArgumentException if {@code caller} sends to Bitbucket Data Center
     */
    public BitbucketGenericApi(final BitbucketCaller caller) {
        super(requireCloud(caller));
        this.caller = caller;
    }

    /**
     * Sends a GET list {@code request} and returns the first page; the page follows the {@code next} link of each
     * answer.
     *
     * @param request GET call without body
     * @param page page request, for example {@link BitbucketPageRequest#byPage()}
     * @param spec what the list returns, built with {@link BitbucketListSpec#cloud}
     * @param <T> item type
     * @return first page
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @throws NullPointerException if an argument is {@code null}
     * @throws IllegalArgumentException if {@code request} is not a GET or has a body, {@code spec} is not a Cloud list,
     *     {@code page} names a page size above the limit of 100, or the query already holds a parameter that
     *     {@code page} sets ({@code pagelen}; {@link BitbucketPageRequest#none()} sets none, so the query may then
     *     carry its own)
     */
    public <T> BitbucketPage<T> list(
            final BitbucketGenericRequest request, final BitbucketPageRequest page, final BitbucketListSpec<T> spec)
            throws IOException {
        requireNonNull(request, "request");
        requireNonNull(page, "page");
        return caller.list(request.toCall(), page, spec);
    }

    private static BitbucketCaller requireCloud(final BitbucketCaller caller) {
        requireNonNull(caller, "caller");
        if (caller.flavor() != BitbucketFlavor.CLOUD) {
            throw new IllegalArgumentException(
                    "this API is for Bitbucket Cloud; the client is configured for Bitbucket Data Center");
        }
        return caller;
    }
}
