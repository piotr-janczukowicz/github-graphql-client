package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseServerInstallationUserAccountsFilterBuilder {

    private GitHubEnterpriseServerUserAccountOrder orderBy;

    private GitHubEnterpriseServerInstallationUserAccountsFilterBuilder() {}

    public static GitHubEnterpriseServerInstallationUserAccountsFilterBuilder builder() {
        return new GitHubEnterpriseServerInstallationUserAccountsFilterBuilder();
    }

    public static GitHubEnterpriseServerInstallationUserAccountsFilterBuilder builder(final GitHubEnterpriseServerInstallationUserAccountsFilter from) {
        return new GitHubEnterpriseServerInstallationUserAccountsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubEnterpriseServerInstallationUserAccountsFilterBuilder orderBy(final GitHubEnterpriseServerUserAccountOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseServerInstallationUserAccountsFilter build() {
        return new GitHubEnterpriseServerInstallationUserAccountsFilter(orderBy);
    }
}
