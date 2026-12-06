package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOwnerInfoSupportEntitlementsFilterBuilder {

    private GitHubEnterpriseMemberOrder orderBy;

    private GitHubEnterpriseOwnerInfoSupportEntitlementsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoSupportEntitlementsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoSupportEntitlementsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoSupportEntitlementsFilterBuilder builder(final GitHubEnterpriseOwnerInfoSupportEntitlementsFilter from) {
        return new GitHubEnterpriseOwnerInfoSupportEntitlementsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubEnterpriseOwnerInfoSupportEntitlementsFilterBuilder orderBy(final GitHubEnterpriseMemberOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoSupportEntitlementsFilter build() {
        return new GitHubEnterpriseOwnerInfoSupportEntitlementsFilter(orderBy);
    }
}
