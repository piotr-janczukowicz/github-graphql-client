package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseTeamOrganizationOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubEnterpriseTeamOrganizationOrderField field;

    private GitHubEnterpriseTeamOrganizationOrderBuilder() {}

    public static GitHubEnterpriseTeamOrganizationOrderBuilder builder() {
        return new GitHubEnterpriseTeamOrganizationOrderBuilder();
    }

    public static GitHubEnterpriseTeamOrganizationOrderBuilder builder(final GitHubEnterpriseTeamOrganizationOrder from) {
        return new GitHubEnterpriseTeamOrganizationOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubEnterpriseTeamOrganizationOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubEnterpriseTeamOrganizationOrderBuilder field(final GitHubEnterpriseTeamOrganizationOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubEnterpriseTeamOrganizationOrder build() {
        return new GitHubEnterpriseTeamOrganizationOrder(direction, field);
    }
}
