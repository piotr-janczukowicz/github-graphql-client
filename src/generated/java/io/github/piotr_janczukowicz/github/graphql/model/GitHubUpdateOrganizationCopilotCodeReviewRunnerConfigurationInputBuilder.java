package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputBuilder {

    private Boolean allowRepositoryCustomization;
    private String clientMutationId;
    private String organizationId;
    private String runnerGroupName;
    private List<String> runnerLabels;
    private GitHubCopilotCodeReviewRunnerType runnerType;

    private GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputBuilder() {}

    public static GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputBuilder builder() {
        return new GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputBuilder();
    }

    public static GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputBuilder builder(final GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInput from) {
        return new GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputBuilder()
                .allowRepositoryCustomization(from.allowRepositoryCustomization())
                .clientMutationId(from.clientMutationId())
                .organizationId(from.organizationId())
                .runnerGroupName(from.runnerGroupName())
                .runnerLabels(from.runnerLabels())
                .runnerType(from.runnerType());
    }

    public GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputBuilder allowRepositoryCustomization(final Boolean allowRepositoryCustomization) {
        this.allowRepositoryCustomization = allowRepositoryCustomization;
        return this;
    }

    public GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputBuilder runnerGroupName(final String runnerGroupName) {
        this.runnerGroupName = runnerGroupName;
        return this;
    }

    public GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputBuilder runnerLabels(final List<String> runnerLabels) {
        this.runnerLabels = runnerLabels;
        return this;
    }

    public GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputBuilder runnerType(final GitHubCopilotCodeReviewRunnerType runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInput build() {
        return new GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInput(allowRepositoryCustomization, clientMutationId, organizationId, runnerGroupName, runnerLabels, runnerType);
    }
}
