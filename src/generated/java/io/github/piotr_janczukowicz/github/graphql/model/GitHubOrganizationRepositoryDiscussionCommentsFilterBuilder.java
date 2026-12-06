package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationRepositoryDiscussionCommentsFilterBuilder {

    private Boolean onlyAnswers;
    private String repositoryId;

    private GitHubOrganizationRepositoryDiscussionCommentsFilterBuilder() {}

    public static GitHubOrganizationRepositoryDiscussionCommentsFilterBuilder builder() {
        return new GitHubOrganizationRepositoryDiscussionCommentsFilterBuilder();
    }

    public static GitHubOrganizationRepositoryDiscussionCommentsFilterBuilder builder(final GitHubOrganizationRepositoryDiscussionCommentsFilter from) {
        return new GitHubOrganizationRepositoryDiscussionCommentsFilterBuilder()
                .onlyAnswers(from.onlyAnswers())
                .repositoryId(from.repositoryId());
    }

    public GitHubOrganizationRepositoryDiscussionCommentsFilterBuilder onlyAnswers(final Boolean onlyAnswers) {
        this.onlyAnswers = onlyAnswers;
        return this;
    }

    public GitHubOrganizationRepositoryDiscussionCommentsFilterBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubOrganizationRepositoryDiscussionCommentsFilter build() {
        return new GitHubOrganizationRepositoryDiscussionCommentsFilter(onlyAnswers, repositoryId);
    }
}
