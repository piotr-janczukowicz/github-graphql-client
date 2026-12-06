package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubOrganizationRepositoryDiscussionsFilterBuilder {

    private Boolean answered;
    private GitHubDiscussionOrder orderBy;
    private String repositoryId;
    private List<GitHubDiscussionState> states;

    private GitHubOrganizationRepositoryDiscussionsFilterBuilder() {}

    public static GitHubOrganizationRepositoryDiscussionsFilterBuilder builder() {
        return new GitHubOrganizationRepositoryDiscussionsFilterBuilder();
    }

    public static GitHubOrganizationRepositoryDiscussionsFilterBuilder builder(final GitHubOrganizationRepositoryDiscussionsFilter from) {
        return new GitHubOrganizationRepositoryDiscussionsFilterBuilder()
                .answered(from.answered())
                .orderBy(from.orderBy())
                .repositoryId(from.repositoryId())
                .states(from.states());
    }

    public GitHubOrganizationRepositoryDiscussionsFilterBuilder answered(final Boolean answered) {
        this.answered = answered;
        return this;
    }

    public GitHubOrganizationRepositoryDiscussionsFilterBuilder orderBy(final GitHubDiscussionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationRepositoryDiscussionsFilterBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubOrganizationRepositoryDiscussionsFilterBuilder states(final List<GitHubDiscussionState> states) {
        this.states = states;
        return this;
    }

    public GitHubOrganizationRepositoryDiscussionsFilter build() {
        return new GitHubOrganizationRepositoryDiscussionsFilter(answered, orderBy, repositoryId, states);
    }
}
