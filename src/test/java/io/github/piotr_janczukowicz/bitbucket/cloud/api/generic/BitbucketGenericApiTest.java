package io.github.piotr_janczukowicz.bitbucket.cloud.api.generic;

import static io.github.piotr_janczukowicz.http.HttpHeaderNames.ACCEPT;
import static io.github.piotr_janczukowicz.http.HttpHeaderNames.CONTENT_TYPE;
import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketListSpec;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiTestClients;
import io.github.piotr_janczukowicz.http.HttpBody;
import io.github.piotr_janczukowicz.http.HttpHeaders;
import io.github.piotr_janczukowicz.http.HttpMethod;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.HttpResponse;
import io.github.piotr_janczukowicz.http.HttpStatus;
import io.github.piotr_janczukowicz.http.client.HttpEmptyResponseException;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketGenericApiTest {

    private static final JsonType<List<String>> STRINGS = JsonTypes.listOf(String.class);
    private static final BitbucketListSpec<String> DATA_CENTER_PAGES = BitbucketListSpec.dataCenter(
            JsonTypes.of(DataCenterValues.class),
            DataCenterValues::values,
            DataCenterValues::isLastPage,
            DataCenterValues::nextPageStart);
    private static final BitbucketListSpec<String> PAGES =
            BitbucketListSpec.cloud(JsonTypes.of(Values.class), Values::values, Values::next, null);

    private HttpTransport transport;

    @BeforeEach
    void setUpTransport() {
        transport = HttpTransportMocks.mock();
    }

    @Test
    void constructor_shouldThrow_whenCallerNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketGenericApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void fetch_shouldDecodeBody_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.OK.code(), "[\"a\",\"b\"]"));

        final List<String> values = api().fetch(BitbucketGenericRequest.get("/versions"), STRINGS);
        final HttpRequest request = HttpTransportMocks.captureSingleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(values).containsExactly("a", "b");
            softly.assertThat(request.method()).isEqualTo(HttpMethod.GET);
            softly.assertThat(request.uri()).hasToString("https://api.bitbucket.org/2.0/versions");
        });
    }

    @Test
    void fetch_shouldThrowBitbucketNotFoundException_whenStatusIsNotFound() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        HttpStatus.NOT_FOUND.code(), "{\"type\":\"error\",\"error\":{\"message\":\"Not Found\"}}"));
        final BitbucketGenericApi api = api();
        final BitbucketGenericRequest request = BitbucketGenericRequest.get("/missing");

        final Throwable thrown = catchThrowable(() -> api.fetch(request, STRINGS));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void fetch_shouldSendBodyAndContentTypeHeader_whenPostWithBodyAndContentType() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.OK.code(), "[]"));
        final BitbucketGenericRequest request = BitbucketGenericRequest.post("/x")
                .withHeaders(HttpHeaders.of(CONTENT_TYPE, "application/json"))
                .withBody(HttpBody.of("{\"a\":1}".getBytes(StandardCharsets.UTF_8)));

        api().fetch(request, STRINGS);
        final HttpRequest sent = HttpTransportMocks.captureSingleRequest(transport);
        final String body = sent.mapBody(bytes -> new String(bytes, StandardCharsets.UTF_8), () -> "");

        assertSoftly(softly -> {
            softly.assertThat(sent.method()).isEqualTo(HttpMethod.POST);
            softly.assertThat(body).isEqualTo("{\"a\":1}");
            softly.assertThat(sent.headers().get(CONTENT_TYPE))
                    .hasValueSatisfying(value -> assertThat(value).contains("application/json"));
        });
    }

    @Test
    void fetch_shouldSendCustomHeaderAndCredentials_whenRequestHasCustomHeaders() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.OK.code(), "[]"));
        final BitbucketGenericRequest request =
                BitbucketGenericRequest.get("/x").withHeaders(HttpHeaders.of(ACCEPT, "text/plain", "X-Custom", "1"));

        api().fetch(request, STRINGS);
        final HttpRequest sent = HttpTransportMocks.captureSingleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(sent.headers().get("Authorization")).contains("Bearer token");
            softly.assertThat(sent.headers().get("X-Custom")).contains("1");
        });
    }

    @Test
    void fetch_shouldThrowHttpEmptyResponseException_whenSuccessfulResponseHasNoBody() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.NO_CONTENT.code(), ""));
        final BitbucketGenericApi api = api();
        final BitbucketGenericRequest request = BitbucketGenericRequest.delete("/x");

        final Throwable thrown = catchThrowable(() -> api.fetch(request, STRINGS));

        assertThat(thrown).isInstanceOf(HttpEmptyResponseException.class);
    }

    @Test
    void send_shouldReturnStatus_whenResponseHasNoBody() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.NO_CONTENT.code(), ""));

        final HttpResponse sent = api().send(BitbucketGenericRequest.delete("/x"));

        assertThat(sent.hasStatus(HttpStatus.NO_CONTENT)).isTrue();
    }

    @Test
    void send_shouldSendHead_whenRequestIsHead() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.OK.code(), ""));

        final HttpResponse sent = api().send(BitbucketGenericRequest.of(HttpMethod.HEAD, "/x"));
        final HttpRequest request = HttpTransportMocks.captureSingleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(request.method()).isEqualTo(HttpMethod.HEAD);
            softly.assertThat(sent.hasStatus(HttpStatus.OK)).isTrue();
        });
    }

    @Test
    void findText_shouldReturnTextWithRequestedAccept_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.OK.code(), "diff --git"));

        final Optional<String> text = api().findText(BitbucketGenericRequest.get("/x"), "text/x-diff");
        final HttpRequest sent = HttpTransportMocks.captureSingleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).contains("diff --git");
            softly.assertThat(sent.headers().get(ACCEPT)).contains("text/x-diff");
        });
    }

    @Test
    void findText_shouldReturnEmpty_whenStatusIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.NOT_FOUND.code(), "{}"));

        final Optional<String> text = api().findText(BitbucketGenericRequest.get("/x"), "text/plain");

        assertThat(text).isEmpty();
    }

    @Test
    void fetch_shouldThrow_whenRequestNull() {
        final BitbucketGenericApi api = api();

        final Throwable thrown = catchThrowable(() -> api.fetch(null, STRINGS));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
    }

    @Test
    void fetch_shouldThrow_whenTypeNull() {
        final BitbucketGenericApi api = api();
        final BitbucketGenericRequest request = BitbucketGenericRequest.get("/x");

        final Throwable thrown = catchThrowable(() -> api.fetch(request, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void send_shouldThrow_whenRequestNull() {
        final BitbucketGenericApi api = api();

        final Throwable thrown = catchThrowable(() -> api.send(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
    }

    @Test
    void findText_shouldThrow_whenRequestNull() {
        final BitbucketGenericApi api = api();

        final Throwable thrown = catchThrowable(() -> api.findText(null, "text/plain"));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
    }

    @Test
    void findText_shouldThrow_whenMediaTypeNull() {
        final BitbucketGenericApi api = api();
        final BitbucketGenericRequest request = BitbucketGenericRequest.get("/x");

        final Throwable thrown = catchThrowable(() -> api.findText(request, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("mediaType");
    }

    @Test
    void list_shouldReturnFirstPage_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.OK.code(), "{\"values\":[\"a\",\"b\"]}"));

        final BitbucketPage<String> page =
                api().list(BitbucketGenericRequest.get("/versions"), BitbucketPageRequest.byPage(), PAGES);
        final HttpRequest sent = HttpTransportMocks.captureSingleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly("a", "b");
            softly.assertThat(sent.uri().getQuery()).isEqualTo("pagelen=100");
        });
    }

    @Test
    void list_shouldReturnFirstPage_whenRequestHasNoPaging() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.OK.code(), "{\"values\":[\"a\"]}"));

        final BitbucketPage<String> page =
                api().list(BitbucketGenericRequest.get("/versions"), BitbucketPageRequest.none(), PAGES);
        final HttpRequest sent = HttpTransportMocks.captureSingleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly("a");
            softly.assertThat(sent.uri().getQuery()).isNull();
        });
    }

    @Test
    void list_shouldThrow_whenRequestIsPost() {
        final BitbucketGenericApi api = api();
        final BitbucketGenericRequest request = BitbucketGenericRequest.post("/versions");
        final BitbucketPageRequest page = BitbucketPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.list(request, page, PAGES));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("GET");
    }

    @Test
    void list_shouldThrow_whenRequestHasBody() {
        final BitbucketGenericApi api = api();
        final BitbucketGenericRequest request =
                BitbucketGenericRequest.get("/versions").withBody(HttpBody.of(new byte[] {1}));
        final BitbucketPageRequest page = BitbucketPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.list(request, page, PAGES));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void list_shouldThrow_whenRequestNull() {
        final BitbucketGenericApi api = api();
        final BitbucketPageRequest page = BitbucketPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.list(null, page, PAGES));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
    }

    @Test
    void list_shouldThrow_whenSpecNull() {
        final BitbucketGenericApi api = api();
        final BitbucketGenericRequest request = BitbucketGenericRequest.get("/versions");
        final BitbucketPageRequest page = BitbucketPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.list(request, page, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("spec");
    }

    @Test
    void list_shouldThrow_whenPageNull() {
        final BitbucketGenericApi api = api();
        final BitbucketGenericRequest request = BitbucketGenericRequest.get("/versions");

        final Throwable thrown = catchThrowable(() -> api.list(request, null, PAGES));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("page");
    }

    @Test
    void list_shouldThrow_whenSpecIsDataCenter() throws Exception {
        final BitbucketGenericApi api = api();
        final BitbucketGenericRequest request = BitbucketGenericRequest.get("/versions");
        final BitbucketPageRequest page = BitbucketPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.list(request, page, DATA_CENTER_PAGES));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("Data Center");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldThrow_whenQueryHoldsPagelenAndThePageSetsIt() throws Exception {
        final BitbucketGenericApi api = api();
        final BitbucketGenericRequest request =
                BitbucketGenericRequest.get("/versions").withQuery(Map.of("pagelen", List.of("5")));
        final BitbucketPageRequest page = BitbucketPageRequest.byPage(2);

        final Throwable thrown = catchThrowable(() -> api.list(request, page, PAGES));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("pagelen");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldThrow_whenThePageSizeIsAboveTheLimit() throws Exception {
        final BitbucketGenericApi api = api();
        final BitbucketGenericRequest request = BitbucketGenericRequest.get("/versions");
        final BitbucketPageRequest page = BitbucketPageRequest.byPage(101);

        final Throwable thrown = catchThrowable(() -> api.list(request, page, PAGES));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("at most 100");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldSendTheQueryPagelen_whenThePageRequestIsNone() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.OK.code(), "{\"values\":[\"a\"]}"));
        final BitbucketGenericRequest request =
                BitbucketGenericRequest.get("/versions").withQuery(Map.of("pagelen", List.of("5")));

        api().list(request, BitbucketPageRequest.none(), PAGES);
        final HttpRequest sent = HttpTransportMocks.captureSingleRequest(transport);

        assertThat(sent.uri().getQuery()).isEqualTo("pagelen=5");
    }

    private record Values(
            @Nullable List<String> values, @Nullable String next) {}

    private record DataCenterValues(
            @Nullable List<String> values,
            @Nullable Boolean isLastPage,
            @Nullable Integer nextPageStart) {}

    private BitbucketGenericApi api() {
        final BitbucketCaller caller = BitbucketApiTestClients.caller(transport);
        return new BitbucketGenericApi(caller);
    }
}
