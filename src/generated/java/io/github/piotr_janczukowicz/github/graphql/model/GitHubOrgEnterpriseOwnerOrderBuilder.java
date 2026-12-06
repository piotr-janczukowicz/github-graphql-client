package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrgEnterpriseOwnerOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubOrgEnterpriseOwnerOrderField field;

    private GitHubOrgEnterpriseOwnerOrderBuilder() {}

    public static GitHubOrgEnterpriseOwnerOrderBuilder builder() {
        return new GitHubOrgEnterpriseOwnerOrderBuilder();
    }

    public static GitHubOrgEnterpriseOwnerOrderBuilder builder(final GitHubOrgEnterpriseOwnerOrder from) {
        return new GitHubOrgEnterpriseOwnerOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubOrgEnterpriseOwnerOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubOrgEnterpriseOwnerOrderBuilder field(final GitHubOrgEnterpriseOwnerOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubOrgEnterpriseOwnerOrder build() {
        return new GitHubOrgEnterpriseOwnerOrder(direction, field);
    }
}
