package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBranchProtectionRuleMatchingRefsFilterBuilder {

    private String query;

    private GitHubBranchProtectionRuleMatchingRefsFilterBuilder() {}

    public static GitHubBranchProtectionRuleMatchingRefsFilterBuilder builder() {
        return new GitHubBranchProtectionRuleMatchingRefsFilterBuilder();
    }

    public static GitHubBranchProtectionRuleMatchingRefsFilterBuilder builder(final GitHubBranchProtectionRuleMatchingRefsFilter from) {
        return new GitHubBranchProtectionRuleMatchingRefsFilterBuilder()
                .query(from.query());
    }

    public GitHubBranchProtectionRuleMatchingRefsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubBranchProtectionRuleMatchingRefsFilter build() {
        return new GitHubBranchProtectionRuleMatchingRefsFilter(query);
    }
}
