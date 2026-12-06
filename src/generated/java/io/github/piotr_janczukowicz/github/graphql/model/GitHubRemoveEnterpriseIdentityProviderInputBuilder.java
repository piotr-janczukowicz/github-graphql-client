package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRemoveEnterpriseIdentityProviderInputBuilder {

    private String clientMutationId;
    private String enterpriseId;

    private GitHubRemoveEnterpriseIdentityProviderInputBuilder() {}

    public static GitHubRemoveEnterpriseIdentityProviderInputBuilder builder() {
        return new GitHubRemoveEnterpriseIdentityProviderInputBuilder();
    }

    public static GitHubRemoveEnterpriseIdentityProviderInputBuilder builder(final GitHubRemoveEnterpriseIdentityProviderInput from) {
        return new GitHubRemoveEnterpriseIdentityProviderInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId());
    }

    public GitHubRemoveEnterpriseIdentityProviderInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRemoveEnterpriseIdentityProviderInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubRemoveEnterpriseIdentityProviderInput build() {
        return new GitHubRemoveEnterpriseIdentityProviderInput(clientMutationId, enterpriseId);
    }
}
