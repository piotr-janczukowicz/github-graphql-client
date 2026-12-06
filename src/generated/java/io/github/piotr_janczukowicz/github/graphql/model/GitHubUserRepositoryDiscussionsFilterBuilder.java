package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUserRepositoryDiscussionsFilterBuilder {

    private Boolean answered;
    private GitHubDiscussionOrder orderBy;
    private String repositoryId;
    private List<GitHubDiscussionState> states;

    private GitHubUserRepositoryDiscussionsFilterBuilder() {}

    public static GitHubUserRepositoryDiscussionsFilterBuilder builder() {
        return new GitHubUserRepositoryDiscussionsFilterBuilder();
    }

    public static GitHubUserRepositoryDiscussionsFilterBuilder builder(final GitHubUserRepositoryDiscussionsFilter from) {
        return new GitHubUserRepositoryDiscussionsFilterBuilder()
                .answered(from.answered())
                .orderBy(from.orderBy())
                .repositoryId(from.repositoryId())
                .states(from.states());
    }

    public GitHubUserRepositoryDiscussionsFilterBuilder answered(final Boolean answered) {
        this.answered = answered;
        return this;
    }

    public GitHubUserRepositoryDiscussionsFilterBuilder orderBy(final GitHubDiscussionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserRepositoryDiscussionsFilterBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubUserRepositoryDiscussionsFilterBuilder states(final List<GitHubDiscussionState> states) {
        this.states = states;
        return this;
    }

    public GitHubUserRepositoryDiscussionsFilter build() {
        return new GitHubUserRepositoryDiscussionsFilter(answered, orderBy, repositoryId, states);
    }
}
