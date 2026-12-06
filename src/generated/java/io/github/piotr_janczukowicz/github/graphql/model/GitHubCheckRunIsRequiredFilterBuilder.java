package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCheckRunIsRequiredFilterBuilder {

    private String pullRequestId;
    private Integer pullRequestNumber;

    private GitHubCheckRunIsRequiredFilterBuilder() {}

    public static GitHubCheckRunIsRequiredFilterBuilder builder() {
        return new GitHubCheckRunIsRequiredFilterBuilder();
    }

    public static GitHubCheckRunIsRequiredFilterBuilder builder(final GitHubCheckRunIsRequiredFilter from) {
        return new GitHubCheckRunIsRequiredFilterBuilder()
                .pullRequestId(from.pullRequestId())
                .pullRequestNumber(from.pullRequestNumber());
    }

    public GitHubCheckRunIsRequiredFilterBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubCheckRunIsRequiredFilterBuilder pullRequestNumber(final Integer pullRequestNumber) {
        this.pullRequestNumber = pullRequestNumber;
        return this;
    }

    public GitHubCheckRunIsRequiredFilter build() {
        return new GitHubCheckRunIsRequiredFilter(pullRequestId, pullRequestNumber);
    }
}
