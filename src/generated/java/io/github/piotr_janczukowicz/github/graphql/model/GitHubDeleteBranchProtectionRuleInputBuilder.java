package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteBranchProtectionRuleInputBuilder {

    private String branchProtectionRuleId;
    private String clientMutationId;

    private GitHubDeleteBranchProtectionRuleInputBuilder() {}

    public static GitHubDeleteBranchProtectionRuleInputBuilder builder() {
        return new GitHubDeleteBranchProtectionRuleInputBuilder();
    }

    public static GitHubDeleteBranchProtectionRuleInputBuilder builder(final GitHubDeleteBranchProtectionRuleInput from) {
        return new GitHubDeleteBranchProtectionRuleInputBuilder()
                .branchProtectionRuleId(from.branchProtectionRuleId())
                .clientMutationId(from.clientMutationId());
    }

    public GitHubDeleteBranchProtectionRuleInputBuilder branchProtectionRuleId(final String branchProtectionRuleId) {
        this.branchProtectionRuleId = branchProtectionRuleId;
        return this;
    }

    public GitHubDeleteBranchProtectionRuleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteBranchProtectionRuleInput build() {
        return new GitHubDeleteBranchProtectionRuleInput(branchProtectionRuleId, clientMutationId);
    }
}
