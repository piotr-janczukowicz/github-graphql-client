package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseServerUserAccountEmailsFilterBuilder {

    private GitHubEnterpriseServerUserAccountEmailOrder orderBy;

    private GitHubEnterpriseServerUserAccountEmailsFilterBuilder() {}

    public static GitHubEnterpriseServerUserAccountEmailsFilterBuilder builder() {
        return new GitHubEnterpriseServerUserAccountEmailsFilterBuilder();
    }

    public static GitHubEnterpriseServerUserAccountEmailsFilterBuilder builder(final GitHubEnterpriseServerUserAccountEmailsFilter from) {
        return new GitHubEnterpriseServerUserAccountEmailsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubEnterpriseServerUserAccountEmailsFilterBuilder orderBy(final GitHubEnterpriseServerUserAccountEmailOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseServerUserAccountEmailsFilter build() {
        return new GitHubEnterpriseServerUserAccountEmailsFilter(orderBy);
    }
}
