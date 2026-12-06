package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseTeamOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubEnterpriseTeamOrderField field;

    private GitHubEnterpriseTeamOrderBuilder() {}

    public static GitHubEnterpriseTeamOrderBuilder builder() {
        return new GitHubEnterpriseTeamOrderBuilder();
    }

    public static GitHubEnterpriseTeamOrderBuilder builder(final GitHubEnterpriseTeamOrder from) {
        return new GitHubEnterpriseTeamOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubEnterpriseTeamOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubEnterpriseTeamOrderBuilder field(final GitHubEnterpriseTeamOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubEnterpriseTeamOrder build() {
        return new GitHubEnterpriseTeamOrder(direction, field);
    }
}
