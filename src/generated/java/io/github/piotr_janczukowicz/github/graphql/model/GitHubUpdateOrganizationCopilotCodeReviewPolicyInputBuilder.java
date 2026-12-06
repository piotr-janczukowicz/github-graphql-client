package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateOrganizationCopilotCodeReviewPolicyInputBuilder {

    private String clientMutationId;
    private String organizationId;
    private GitHubOrganizationCopilotCodeReviewPolicyState state;

    private GitHubUpdateOrganizationCopilotCodeReviewPolicyInputBuilder() {}

    public static GitHubUpdateOrganizationCopilotCodeReviewPolicyInputBuilder builder() {
        return new GitHubUpdateOrganizationCopilotCodeReviewPolicyInputBuilder();
    }

    public static GitHubUpdateOrganizationCopilotCodeReviewPolicyInputBuilder builder(final GitHubUpdateOrganizationCopilotCodeReviewPolicyInput from) {
        return new GitHubUpdateOrganizationCopilotCodeReviewPolicyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .organizationId(from.organizationId())
                .state(from.state());
    }

    public GitHubUpdateOrganizationCopilotCodeReviewPolicyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateOrganizationCopilotCodeReviewPolicyInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubUpdateOrganizationCopilotCodeReviewPolicyInputBuilder state(final GitHubOrganizationCopilotCodeReviewPolicyState state) {
        this.state = state;
        return this;
    }

    public GitHubUpdateOrganizationCopilotCodeReviewPolicyInput build() {
        return new GitHubUpdateOrganizationCopilotCodeReviewPolicyInput(clientMutationId, organizationId, state);
    }
}
