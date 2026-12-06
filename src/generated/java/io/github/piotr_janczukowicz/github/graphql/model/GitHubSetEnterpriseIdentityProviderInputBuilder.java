package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetEnterpriseIdentityProviderInputBuilder {

    private String clientMutationId;
    private GitHubSamlDigestAlgorithm digestMethod;
    private String enterpriseId;
    private String idpCertificate;
    private String issuer;
    private GitHubSamlSignatureAlgorithm signatureMethod;
    private String ssoUrl;

    private GitHubSetEnterpriseIdentityProviderInputBuilder() {}

    public static GitHubSetEnterpriseIdentityProviderInputBuilder builder() {
        return new GitHubSetEnterpriseIdentityProviderInputBuilder();
    }

    public static GitHubSetEnterpriseIdentityProviderInputBuilder builder(final GitHubSetEnterpriseIdentityProviderInput from) {
        return new GitHubSetEnterpriseIdentityProviderInputBuilder()
                .clientMutationId(from.clientMutationId())
                .digestMethod(from.digestMethod())
                .enterpriseId(from.enterpriseId())
                .idpCertificate(from.idpCertificate())
                .issuer(from.issuer())
                .signatureMethod(from.signatureMethod())
                .ssoUrl(from.ssoUrl());
    }

    public GitHubSetEnterpriseIdentityProviderInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubSetEnterpriseIdentityProviderInputBuilder digestMethod(final GitHubSamlDigestAlgorithm digestMethod) {
        this.digestMethod = digestMethod;
        return this;
    }

    public GitHubSetEnterpriseIdentityProviderInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubSetEnterpriseIdentityProviderInputBuilder idpCertificate(final String idpCertificate) {
        this.idpCertificate = idpCertificate;
        return this;
    }

    public GitHubSetEnterpriseIdentityProviderInputBuilder issuer(final String issuer) {
        this.issuer = issuer;
        return this;
    }

    public GitHubSetEnterpriseIdentityProviderInputBuilder signatureMethod(final GitHubSamlSignatureAlgorithm signatureMethod) {
        this.signatureMethod = signatureMethod;
        return this;
    }

    public GitHubSetEnterpriseIdentityProviderInputBuilder ssoUrl(final String ssoUrl) {
        this.ssoUrl = ssoUrl;
        return this;
    }

    public GitHubSetEnterpriseIdentityProviderInput build() {
        return new GitHubSetEnterpriseIdentityProviderInput(clientMutationId, digestMethod, enterpriseId, idpCertificate, issuer, signatureMethod, ssoUrl);
    }
}
