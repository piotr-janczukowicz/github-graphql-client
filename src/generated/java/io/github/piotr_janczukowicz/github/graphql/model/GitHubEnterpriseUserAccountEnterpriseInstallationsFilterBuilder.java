package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseUserAccountEnterpriseInstallationsFilterBuilder {

    private GitHubEnterpriseServerInstallationOrder orderBy;
    private String query;
    private GitHubEnterpriseUserAccountMembershipRole role;

    private GitHubEnterpriseUserAccountEnterpriseInstallationsFilterBuilder() {}

    public static GitHubEnterpriseUserAccountEnterpriseInstallationsFilterBuilder builder() {
        return new GitHubEnterpriseUserAccountEnterpriseInstallationsFilterBuilder();
    }

    public static GitHubEnterpriseUserAccountEnterpriseInstallationsFilterBuilder builder(final GitHubEnterpriseUserAccountEnterpriseInstallationsFilter from) {
        return new GitHubEnterpriseUserAccountEnterpriseInstallationsFilterBuilder()
                .orderBy(from.orderBy())
                .query(from.query())
                .role(from.role());
    }

    public GitHubEnterpriseUserAccountEnterpriseInstallationsFilterBuilder orderBy(final GitHubEnterpriseServerInstallationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseUserAccountEnterpriseInstallationsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubEnterpriseUserAccountEnterpriseInstallationsFilterBuilder role(final GitHubEnterpriseUserAccountMembershipRole role) {
        this.role = role;
        return this;
    }

    public GitHubEnterpriseUserAccountEnterpriseInstallationsFilter build() {
        return new GitHubEnterpriseUserAccountEnterpriseInstallationsFilter(orderBy, query, role);
    }
}
