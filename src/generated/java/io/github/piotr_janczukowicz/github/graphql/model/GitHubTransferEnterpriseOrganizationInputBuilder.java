package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTransferEnterpriseOrganizationInputBuilder {

    private String clientMutationId;
    private String destinationEnterpriseId;
    private String organizationId;

    private GitHubTransferEnterpriseOrganizationInputBuilder() {}

    public static GitHubTransferEnterpriseOrganizationInputBuilder builder() {
        return new GitHubTransferEnterpriseOrganizationInputBuilder();
    }

    public static GitHubTransferEnterpriseOrganizationInputBuilder builder(final GitHubTransferEnterpriseOrganizationInput from) {
        return new GitHubTransferEnterpriseOrganizationInputBuilder()
                .clientMutationId(from.clientMutationId())
                .destinationEnterpriseId(from.destinationEnterpriseId())
                .organizationId(from.organizationId());
    }

    public GitHubTransferEnterpriseOrganizationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubTransferEnterpriseOrganizationInputBuilder destinationEnterpriseId(final String destinationEnterpriseId) {
        this.destinationEnterpriseId = destinationEnterpriseId;
        return this;
    }

    public GitHubTransferEnterpriseOrganizationInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubTransferEnterpriseOrganizationInput build() {
        return new GitHubTransferEnterpriseOrganizationInput(clientMutationId, destinationEnterpriseId, organizationId);
    }
}
