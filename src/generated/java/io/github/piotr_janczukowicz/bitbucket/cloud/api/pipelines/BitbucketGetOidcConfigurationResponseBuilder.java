package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketGetOidcConfigurationResponseBuilder {

    private String issuer;
    private String jwksUri;
    private List<String> responseTypesSupported;
    private List<String> subjectTypesSupported;
    private List<String> idTokenSigningAlgValuesSupported;
    private List<String> claimsSupported;
    private Map<String, Object> additionalProperties;

    private BitbucketGetOidcConfigurationResponseBuilder() {}

    public static BitbucketGetOidcConfigurationResponseBuilder builder() {
        return new BitbucketGetOidcConfigurationResponseBuilder();
    }

    public static BitbucketGetOidcConfigurationResponseBuilder builder(final BitbucketGetOidcConfigurationResponse from) {
        return new BitbucketGetOidcConfigurationResponseBuilder()
                .issuer(from.issuer())
                .jwksUri(from.jwksUri())
                .responseTypesSupported(from.responseTypesSupported())
                .subjectTypesSupported(from.subjectTypesSupported())
                .idTokenSigningAlgValuesSupported(from.idTokenSigningAlgValuesSupported())
                .claimsSupported(from.claimsSupported())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketGetOidcConfigurationResponseBuilder issuer(final String issuer) {
        this.issuer = issuer;
        return this;
    }

    public BitbucketGetOidcConfigurationResponseBuilder jwksUri(final String jwksUri) {
        this.jwksUri = jwksUri;
        return this;
    }

    public BitbucketGetOidcConfigurationResponseBuilder responseTypesSupported(final List<String> responseTypesSupported) {
        this.responseTypesSupported = responseTypesSupported;
        return this;
    }

    public BitbucketGetOidcConfigurationResponseBuilder subjectTypesSupported(final List<String> subjectTypesSupported) {
        this.subjectTypesSupported = subjectTypesSupported;
        return this;
    }

    public BitbucketGetOidcConfigurationResponseBuilder idTokenSigningAlgValuesSupported(final List<String> idTokenSigningAlgValuesSupported) {
        this.idTokenSigningAlgValuesSupported = idTokenSigningAlgValuesSupported;
        return this;
    }

    public BitbucketGetOidcConfigurationResponseBuilder claimsSupported(final List<String> claimsSupported) {
        this.claimsSupported = claimsSupported;
        return this;
    }

    public BitbucketGetOidcConfigurationResponseBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketGetOidcConfigurationResponse build() {
        return new BitbucketGetOidcConfigurationResponse(issuer, jwksUri, responseTypesSupported, subjectTypesSupported, idTokenSigningAlgValuesSupported, claimsSupported, additionalProperties);
    }
}
