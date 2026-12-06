package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateOrganizationWebCommitSignoffSettingInputBuilder {

    private String clientMutationId;
    private String organizationId;
    private Boolean webCommitSignoffRequired;

    private GitHubUpdateOrganizationWebCommitSignoffSettingInputBuilder() {}

    public static GitHubUpdateOrganizationWebCommitSignoffSettingInputBuilder builder() {
        return new GitHubUpdateOrganizationWebCommitSignoffSettingInputBuilder();
    }

    public static GitHubUpdateOrganizationWebCommitSignoffSettingInputBuilder builder(final GitHubUpdateOrganizationWebCommitSignoffSettingInput from) {
        return new GitHubUpdateOrganizationWebCommitSignoffSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .organizationId(from.organizationId())
                .webCommitSignoffRequired(from.webCommitSignoffRequired());
    }

    public GitHubUpdateOrganizationWebCommitSignoffSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateOrganizationWebCommitSignoffSettingInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubUpdateOrganizationWebCommitSignoffSettingInputBuilder webCommitSignoffRequired(final Boolean webCommitSignoffRequired) {
        this.webCommitSignoffRequired = webCommitSignoffRequired;
        return this;
    }

    public GitHubUpdateOrganizationWebCommitSignoffSettingInput build() {
        return new GitHubUpdateOrganizationWebCommitSignoffSettingInput(clientMutationId, organizationId, webCommitSignoffRequired);
    }
}
