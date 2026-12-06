package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateRepositoryCopilotCodeReviewSettingsInputBuilder {

    private String clientMutationId;
    private Boolean crossRepoContextEnabled;
    private Boolean customInstructionsEnabled;
    private Boolean mcpEnabled;
    private String repositoryId;
    private GitHubRepositoryCopilotCodeReviewEffortSetting reviewEffort;
    private GitHubCopilotCodeReviewSeverityFilter severityFilter;

    private GitHubUpdateRepositoryCopilotCodeReviewSettingsInputBuilder() {}

    public static GitHubUpdateRepositoryCopilotCodeReviewSettingsInputBuilder builder() {
        return new GitHubUpdateRepositoryCopilotCodeReviewSettingsInputBuilder();
    }

    public static GitHubUpdateRepositoryCopilotCodeReviewSettingsInputBuilder builder(final GitHubUpdateRepositoryCopilotCodeReviewSettingsInput from) {
        return new GitHubUpdateRepositoryCopilotCodeReviewSettingsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .crossRepoContextEnabled(from.crossRepoContextEnabled())
                .customInstructionsEnabled(from.customInstructionsEnabled())
                .mcpEnabled(from.mcpEnabled())
                .repositoryId(from.repositoryId())
                .reviewEffort(from.reviewEffort())
                .severityFilter(from.severityFilter());
    }

    public GitHubUpdateRepositoryCopilotCodeReviewSettingsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateRepositoryCopilotCodeReviewSettingsInputBuilder crossRepoContextEnabled(final Boolean crossRepoContextEnabled) {
        this.crossRepoContextEnabled = crossRepoContextEnabled;
        return this;
    }

    public GitHubUpdateRepositoryCopilotCodeReviewSettingsInputBuilder customInstructionsEnabled(final Boolean customInstructionsEnabled) {
        this.customInstructionsEnabled = customInstructionsEnabled;
        return this;
    }

    public GitHubUpdateRepositoryCopilotCodeReviewSettingsInputBuilder mcpEnabled(final Boolean mcpEnabled) {
        this.mcpEnabled = mcpEnabled;
        return this;
    }

    public GitHubUpdateRepositoryCopilotCodeReviewSettingsInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubUpdateRepositoryCopilotCodeReviewSettingsInputBuilder reviewEffort(final GitHubRepositoryCopilotCodeReviewEffortSetting reviewEffort) {
        this.reviewEffort = reviewEffort;
        return this;
    }

    public GitHubUpdateRepositoryCopilotCodeReviewSettingsInputBuilder severityFilter(final GitHubCopilotCodeReviewSeverityFilter severityFilter) {
        this.severityFilter = severityFilter;
        return this;
    }

    public GitHubUpdateRepositoryCopilotCodeReviewSettingsInput build() {
        return new GitHubUpdateRepositoryCopilotCodeReviewSettingsInput(clientMutationId, crossRepoContextEnabled, customInstructionsEnabled, mcpEnabled, repositoryId, reviewEffort, severityFilter);
    }
}
