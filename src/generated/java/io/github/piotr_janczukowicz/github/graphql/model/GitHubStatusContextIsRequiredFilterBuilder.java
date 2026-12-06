package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubStatusContextIsRequiredFilterBuilder {

    private String pullRequestId;
    private Integer pullRequestNumber;

    private GitHubStatusContextIsRequiredFilterBuilder() {}

    public static GitHubStatusContextIsRequiredFilterBuilder builder() {
        return new GitHubStatusContextIsRequiredFilterBuilder();
    }

    public static GitHubStatusContextIsRequiredFilterBuilder builder(final GitHubStatusContextIsRequiredFilter from) {
        return new GitHubStatusContextIsRequiredFilterBuilder()
                .pullRequestId(from.pullRequestId())
                .pullRequestNumber(from.pullRequestNumber());
    }

    public GitHubStatusContextIsRequiredFilterBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubStatusContextIsRequiredFilterBuilder pullRequestNumber(final Integer pullRequestNumber) {
        this.pullRequestNumber = pullRequestNumber;
        return this;
    }

    public GitHubStatusContextIsRequiredFilter build() {
        return new GitHubStatusContextIsRequiredFilter(pullRequestId, pullRequestNumber);
    }
}
