package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateOrganizationCopilotCodeReviewSettingsInputBuilder {

    private String clientMutationId;
    private GitHubOrganizationCopilotCodeReviewEffortSetting defaultReviewEffort;
    private String organizationId;

    private GitHubUpdateOrganizationCopilotCodeReviewSettingsInputBuilder() {}

    public static GitHubUpdateOrganizationCopilotCodeReviewSettingsInputBuilder builder() {
        return new GitHubUpdateOrganizationCopilotCodeReviewSettingsInputBuilder();
    }

    public static GitHubUpdateOrganizationCopilotCodeReviewSettingsInputBuilder builder(final GitHubUpdateOrganizationCopilotCodeReviewSettingsInput from) {
        return new GitHubUpdateOrganizationCopilotCodeReviewSettingsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .defaultReviewEffort(from.defaultReviewEffort())
                .organizationId(from.organizationId());
    }

    public GitHubUpdateOrganizationCopilotCodeReviewSettingsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateOrganizationCopilotCodeReviewSettingsInputBuilder defaultReviewEffort(final GitHubOrganizationCopilotCodeReviewEffortSetting defaultReviewEffort) {
        this.defaultReviewEffort = defaultReviewEffort;
        return this;
    }

    public GitHubUpdateOrganizationCopilotCodeReviewSettingsInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubUpdateOrganizationCopilotCodeReviewSettingsInput build() {
        return new GitHubUpdateOrganizationCopilotCodeReviewSettingsInput(clientMutationId, defaultReviewEffort, organizationId);
    }
}
