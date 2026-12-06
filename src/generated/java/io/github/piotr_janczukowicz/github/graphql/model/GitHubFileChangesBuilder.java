package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubFileChangesBuilder {

    private List<GitHubFileAddition> additions;
    private List<GitHubFileDeletion> deletions;

    private GitHubFileChangesBuilder() {}

    public static GitHubFileChangesBuilder builder() {
        return new GitHubFileChangesBuilder();
    }

    public static GitHubFileChangesBuilder builder(final GitHubFileChanges from) {
        return new GitHubFileChangesBuilder()
                .additions(from.additions())
                .deletions(from.deletions());
    }

    public GitHubFileChangesBuilder additions(final List<GitHubFileAddition> additions) {
        this.additions = additions;
        return this;
    }

    public GitHubFileChangesBuilder deletions(final List<GitHubFileDeletion> deletions) {
        this.deletions = deletions;
        return this;
    }

    public GitHubFileChanges build() {
        return new GitHubFileChanges(additions, deletions);
    }
}
