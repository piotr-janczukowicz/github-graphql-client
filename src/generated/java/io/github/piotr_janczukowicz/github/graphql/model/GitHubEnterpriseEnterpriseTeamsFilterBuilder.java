package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubEnterpriseEnterpriseTeamsFilterBuilder {

    private GitHubEnterpriseTeamOrder orderBy;
    private String query;
    private List<String> userLogins;

    private GitHubEnterpriseEnterpriseTeamsFilterBuilder() {}

    public static GitHubEnterpriseEnterpriseTeamsFilterBuilder builder() {
        return new GitHubEnterpriseEnterpriseTeamsFilterBuilder();
    }

    public static GitHubEnterpriseEnterpriseTeamsFilterBuilder builder(final GitHubEnterpriseEnterpriseTeamsFilter from) {
        return new GitHubEnterpriseEnterpriseTeamsFilterBuilder()
                .orderBy(from.orderBy())
                .query(from.query())
                .userLogins(from.userLogins());
    }

    public GitHubEnterpriseEnterpriseTeamsFilterBuilder orderBy(final GitHubEnterpriseTeamOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseEnterpriseTeamsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubEnterpriseEnterpriseTeamsFilterBuilder userLogins(final List<String> userLogins) {
        this.userLogins = userLogins;
        return this;
    }

    public GitHubEnterpriseEnterpriseTeamsFilter build() {
        return new GitHubEnterpriseEnterpriseTeamsFilter(orderBy, query, userLogins);
    }
}
