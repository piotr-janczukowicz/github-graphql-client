package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserRepositoryDiscussionCommentsFilterBuilder {

    private Boolean onlyAnswers;
    private String repositoryId;

    private GitHubUserRepositoryDiscussionCommentsFilterBuilder() {}

    public static GitHubUserRepositoryDiscussionCommentsFilterBuilder builder() {
        return new GitHubUserRepositoryDiscussionCommentsFilterBuilder();
    }

    public static GitHubUserRepositoryDiscussionCommentsFilterBuilder builder(final GitHubUserRepositoryDiscussionCommentsFilter from) {
        return new GitHubUserRepositoryDiscussionCommentsFilterBuilder()
                .onlyAnswers(from.onlyAnswers())
                .repositoryId(from.repositoryId());
    }

    public GitHubUserRepositoryDiscussionCommentsFilterBuilder onlyAnswers(final Boolean onlyAnswers) {
        this.onlyAnswers = onlyAnswers;
        return this;
    }

    public GitHubUserRepositoryDiscussionCommentsFilterBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubUserRepositoryDiscussionCommentsFilter build() {
        return new GitHubUserRepositoryDiscussionCommentsFilter(onlyAnswers, repositoryId);
    }
}
