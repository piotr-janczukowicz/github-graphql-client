package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTopicRelatedTopicsFilterBuilder {

    private Integer first;

    private GitHubTopicRelatedTopicsFilterBuilder() {}

    public static GitHubTopicRelatedTopicsFilterBuilder builder() {
        return new GitHubTopicRelatedTopicsFilterBuilder();
    }

    public static GitHubTopicRelatedTopicsFilterBuilder builder(final GitHubTopicRelatedTopicsFilter from) {
        return new GitHubTopicRelatedTopicsFilterBuilder()
                .first(from.first());
    }

    public GitHubTopicRelatedTopicsFilterBuilder first(final Integer first) {
        this.first = first;
        return this;
    }

    public GitHubTopicRelatedTopicsFilter build() {
        return new GitHubTopicRelatedTopicsFilter(first);
    }
}
