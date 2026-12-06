package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesInputBuilder {

    private String clientMutationId;
    private String enterpriseId;

    private GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesInputBuilder() {}

    public static GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesInputBuilder builder() {
        return new GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesInputBuilder();
    }

    public static GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesInputBuilder builder(final GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesInput from) {
        return new GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId());
    }

    public GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesInput build() {
        return new GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesInput(clientMutationId, enterpriseId);
    }
}
