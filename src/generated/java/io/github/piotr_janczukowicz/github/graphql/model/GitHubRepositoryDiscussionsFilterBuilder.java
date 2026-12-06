package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryDiscussionsFilterBuilder {

    private Boolean answered;
    private String categoryId;
    private GitHubDiscussionOrder orderBy;
    private List<GitHubDiscussionState> states;

    private GitHubRepositoryDiscussionsFilterBuilder() {}

    public static GitHubRepositoryDiscussionsFilterBuilder builder() {
        return new GitHubRepositoryDiscussionsFilterBuilder();
    }

    public static GitHubRepositoryDiscussionsFilterBuilder builder(final GitHubRepositoryDiscussionsFilter from) {
        return new GitHubRepositoryDiscussionsFilterBuilder()
                .answered(from.answered())
                .categoryId(from.categoryId())
                .orderBy(from.orderBy())
                .states(from.states());
    }

    public GitHubRepositoryDiscussionsFilterBuilder answered(final Boolean answered) {
        this.answered = answered;
        return this;
    }

    public GitHubRepositoryDiscussionsFilterBuilder categoryId(final String categoryId) {
        this.categoryId = categoryId;
        return this;
    }

    public GitHubRepositoryDiscussionsFilterBuilder orderBy(final GitHubDiscussionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRepositoryDiscussionsFilterBuilder states(final List<GitHubDiscussionState> states) {
        this.states = states;
        return this;
    }

    public GitHubRepositoryDiscussionsFilter build() {
        return new GitHubRepositoryDiscussionsFilter(answered, categoryId, orderBy, states);
    }
}
