package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInputBuilder {

    private String clientMutationId;
    private Boolean forkingEnabled;
    private String organizationId;

    private GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInputBuilder() {}

    public static GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInputBuilder builder() {
        return new GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInputBuilder();
    }

    public static GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInputBuilder builder(final GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInput from) {
        return new GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .forkingEnabled(from.forkingEnabled())
                .organizationId(from.organizationId());
    }

    public GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInputBuilder forkingEnabled(final Boolean forkingEnabled) {
        this.forkingEnabled = forkingEnabled;
        return this;
    }

    public GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInput build() {
        return new GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInput(clientMutationId, forkingEnabled, organizationId);
    }
}
