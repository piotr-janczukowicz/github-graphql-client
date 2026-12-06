package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationMannequinsFilterBuilder {

    private String login;
    private GitHubMannequinOrder orderBy;

    private GitHubOrganizationMannequinsFilterBuilder() {}

    public static GitHubOrganizationMannequinsFilterBuilder builder() {
        return new GitHubOrganizationMannequinsFilterBuilder();
    }

    public static GitHubOrganizationMannequinsFilterBuilder builder(final GitHubOrganizationMannequinsFilter from) {
        return new GitHubOrganizationMannequinsFilterBuilder()
                .login(from.login())
                .orderBy(from.orderBy());
    }

    public GitHubOrganizationMannequinsFilterBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubOrganizationMannequinsFilterBuilder orderBy(final GitHubMannequinOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationMannequinsFilter build() {
        return new GitHubOrganizationMannequinsFilter(login, orderBy);
    }
}
