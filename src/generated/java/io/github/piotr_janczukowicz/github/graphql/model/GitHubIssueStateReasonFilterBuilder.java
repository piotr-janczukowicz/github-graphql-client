package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueStateReasonFilterBuilder {

    private Boolean enableDuplicate;

    private GitHubIssueStateReasonFilterBuilder() {}

    public static GitHubIssueStateReasonFilterBuilder builder() {
        return new GitHubIssueStateReasonFilterBuilder();
    }

    public static GitHubIssueStateReasonFilterBuilder builder(final GitHubIssueStateReasonFilter from) {
        return new GitHubIssueStateReasonFilterBuilder()
                .enableDuplicate(from.enableDuplicate());
    }

    public GitHubIssueStateReasonFilterBuilder enableDuplicate(final Boolean enableDuplicate) {
        this.enableDuplicate = enableDuplicate;
        return this;
    }

    public GitHubIssueStateReasonFilter build() {
        return new GitHubIssueStateReasonFilter(enableDuplicate);
    }
}
