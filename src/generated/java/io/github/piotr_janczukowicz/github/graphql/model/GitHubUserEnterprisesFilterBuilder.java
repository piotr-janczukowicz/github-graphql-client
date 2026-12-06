package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserEnterprisesFilterBuilder {

    private GitHubEnterpriseMembershipType membershipType;
    private GitHubEnterpriseOrder orderBy;

    private GitHubUserEnterprisesFilterBuilder() {}

    public static GitHubUserEnterprisesFilterBuilder builder() {
        return new GitHubUserEnterprisesFilterBuilder();
    }

    public static GitHubUserEnterprisesFilterBuilder builder(final GitHubUserEnterprisesFilter from) {
        return new GitHubUserEnterprisesFilterBuilder()
                .membershipType(from.membershipType())
                .orderBy(from.orderBy());
    }

    public GitHubUserEnterprisesFilterBuilder membershipType(final GitHubEnterpriseMembershipType membershipType) {
        this.membershipType = membershipType;
        return this;
    }

    public GitHubUserEnterprisesFilterBuilder orderBy(final GitHubEnterpriseOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserEnterprisesFilter build() {
        return new GitHubUserEnterprisesFilter(membershipType, orderBy);
    }
}
