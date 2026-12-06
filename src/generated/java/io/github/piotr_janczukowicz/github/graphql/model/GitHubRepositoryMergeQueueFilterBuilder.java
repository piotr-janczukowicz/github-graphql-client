package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryMergeQueueFilterBuilder {

    private String branch;

    private GitHubRepositoryMergeQueueFilterBuilder() {}

    public static GitHubRepositoryMergeQueueFilterBuilder builder() {
        return new GitHubRepositoryMergeQueueFilterBuilder();
    }

    public static GitHubRepositoryMergeQueueFilterBuilder builder(final GitHubRepositoryMergeQueueFilter from) {
        return new GitHubRepositoryMergeQueueFilterBuilder()
                .branch(from.branch());
    }

    public GitHubRepositoryMergeQueueFilterBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitHubRepositoryMergeQueueFilter build() {
        return new GitHubRepositoryMergeQueueFilter(branch);
    }
}
