package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseCopilotCodeReviewPolicyInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private GitHubEnterpriseCopilotCodeReviewPolicyState policyState;

    private GitHubUpdateEnterpriseCopilotCodeReviewPolicyInputBuilder() {}

    public static GitHubUpdateEnterpriseCopilotCodeReviewPolicyInputBuilder builder() {
        return new GitHubUpdateEnterpriseCopilotCodeReviewPolicyInputBuilder();
    }

    public static GitHubUpdateEnterpriseCopilotCodeReviewPolicyInputBuilder builder(final GitHubUpdateEnterpriseCopilotCodeReviewPolicyInput from) {
        return new GitHubUpdateEnterpriseCopilotCodeReviewPolicyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .policyState(from.policyState());
    }

    public GitHubUpdateEnterpriseCopilotCodeReviewPolicyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateEnterpriseCopilotCodeReviewPolicyInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubUpdateEnterpriseCopilotCodeReviewPolicyInputBuilder policyState(final GitHubEnterpriseCopilotCodeReviewPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubUpdateEnterpriseCopilotCodeReviewPolicyInput build() {
        return new GitHubUpdateEnterpriseCopilotCodeReviewPolicyInput(clientMutationId, enterpriseId, policyState);
    }
}
