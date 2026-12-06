package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryCollaboratorsFilterBuilder {

    private GitHubCollaboratorAffiliation affiliation;
    private String login;
    private String query;

    private GitHubRepositoryCollaboratorsFilterBuilder() {}

    public static GitHubRepositoryCollaboratorsFilterBuilder builder() {
        return new GitHubRepositoryCollaboratorsFilterBuilder();
    }

    public static GitHubRepositoryCollaboratorsFilterBuilder builder(final GitHubRepositoryCollaboratorsFilter from) {
        return new GitHubRepositoryCollaboratorsFilterBuilder()
                .affiliation(from.affiliation())
                .login(from.login())
                .query(from.query());
    }

    public GitHubRepositoryCollaboratorsFilterBuilder affiliation(final GitHubCollaboratorAffiliation affiliation) {
        this.affiliation = affiliation;
        return this;
    }

    public GitHubRepositoryCollaboratorsFilterBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubRepositoryCollaboratorsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubRepositoryCollaboratorsFilter build() {
        return new GitHubRepositoryCollaboratorsFilter(affiliation, login, query);
    }
}
