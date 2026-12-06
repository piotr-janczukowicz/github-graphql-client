package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryMentionableUsersFilterBuilder {

    private String query;

    private GitHubRepositoryMentionableUsersFilterBuilder() {}

    public static GitHubRepositoryMentionableUsersFilterBuilder builder() {
        return new GitHubRepositoryMentionableUsersFilterBuilder();
    }

    public static GitHubRepositoryMentionableUsersFilterBuilder builder(final GitHubRepositoryMentionableUsersFilter from) {
        return new GitHubRepositoryMentionableUsersFilterBuilder()
                .query(from.query());
    }

    public GitHubRepositoryMentionableUsersFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubRepositoryMentionableUsersFilter build() {
        return new GitHubRepositoryMentionableUsersFilter(query);
    }
}
