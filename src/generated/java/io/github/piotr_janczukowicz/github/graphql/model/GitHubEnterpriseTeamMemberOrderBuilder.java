package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseTeamMemberOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubEnterpriseTeamMemberOrderField field;

    private GitHubEnterpriseTeamMemberOrderBuilder() {}

    public static GitHubEnterpriseTeamMemberOrderBuilder builder() {
        return new GitHubEnterpriseTeamMemberOrderBuilder();
    }

    public static GitHubEnterpriseTeamMemberOrderBuilder builder(final GitHubEnterpriseTeamMemberOrder from) {
        return new GitHubEnterpriseTeamMemberOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubEnterpriseTeamMemberOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubEnterpriseTeamMemberOrderBuilder field(final GitHubEnterpriseTeamMemberOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubEnterpriseTeamMemberOrder build() {
        return new GitHubEnterpriseTeamMemberOrder(direction, field);
    }
}
