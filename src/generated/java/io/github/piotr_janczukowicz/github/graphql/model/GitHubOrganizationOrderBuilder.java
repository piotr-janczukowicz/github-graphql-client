package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubOrganizationOrderField field;

    private GitHubOrganizationOrderBuilder() {}

    public static GitHubOrganizationOrderBuilder builder() {
        return new GitHubOrganizationOrderBuilder();
    }

    public static GitHubOrganizationOrderBuilder builder(final GitHubOrganizationOrder from) {
        return new GitHubOrganizationOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubOrganizationOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubOrganizationOrderBuilder field(final GitHubOrganizationOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubOrganizationOrder build() {
        return new GitHubOrganizationOrder(direction, field);
    }
}
