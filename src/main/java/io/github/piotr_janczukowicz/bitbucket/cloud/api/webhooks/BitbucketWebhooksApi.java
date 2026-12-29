package io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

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

public final class BitbucketWebhooksApi extends BitbucketResourceApi {
    private static final PathTemplate LIST_HOOK_EVENTS = PathTemplate.of("/hook_events");
    private static final PathTemplate LIST_HOOK_EVENTS_FOR_RESOURCE = PathTemplate.of("/hook_events/{subject_type}");
    private static final BitbucketListSpec<BitbucketHookEvent> PAGINATED_HOOK_EVENTS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedHookEvents.class),
                    BitbucketPaginatedHookEvents::values,
                    BitbucketPaginatedHookEvents::next,
                    BitbucketPaginatedHookEvents::size);

    public BitbucketWebhooksApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * List hook events ({@code GET /hook_events}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketSubjectTypes listHookEvents() throws IOException {
        return caller.fetch(get(LIST_HOOK_EVENTS), BitbucketSubjectTypes.class);
    }

    /**
     * List hook events for resource ({@code GET /hook_events/{subject_type}}).
     *
     * @param subjectType the subject type
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code subjectType} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketHookEvent> listHookEventsForResource(
            final BitbucketListHookEventsForResourceSubjectType subjectType) throws IOException {
        return listHookEventsForResource(subjectType, BitbucketPageRequest.byPage());
    }

    /**
     * List hook events for resource ({@code GET /hook_events/{subject_type}}).
     *
     * @param subjectType the subject type
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code subjectType} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketHookEvent> listHookEventsForResource(
            final BitbucketListHookEventsForResourceSubjectType subjectType, final BitbucketPageRequest request)
            throws IOException {
        requireNonNull(subjectType, "subjectType");
        requireNonNull(request, "request");
        return list(
                LIST_HOOK_EVENTS_FOR_RESOURCE, Map.of(), request, PAGINATED_HOOK_EVENTS_PAGE_SPEC, subjectType.value());
    }
}
