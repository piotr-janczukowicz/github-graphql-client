package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserHovercardFilterBuilder {

    private String primarySubjectId;

    private GitHubUserHovercardFilterBuilder() {}

    public static GitHubUserHovercardFilterBuilder builder() {
        return new GitHubUserHovercardFilterBuilder();
    }

    public static GitHubUserHovercardFilterBuilder builder(final GitHubUserHovercardFilter from) {
        return new GitHubUserHovercardFilterBuilder()
                .primarySubjectId(from.primarySubjectId());
    }

    public GitHubUserHovercardFilterBuilder primarySubjectId(final String primarySubjectId) {
        this.primarySubjectId = primarySubjectId;
        return this;
    }

    public GitHubUserHovercardFilter build() {
        return new GitHubUserHovercardFilter(primarySubjectId);
    }
}
