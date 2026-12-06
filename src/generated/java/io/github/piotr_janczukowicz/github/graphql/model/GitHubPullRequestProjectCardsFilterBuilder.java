package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubPullRequestProjectCardsFilterBuilder {

    private List<GitHubProjectCardArchivedState> archivedStates;

    private GitHubPullRequestProjectCardsFilterBuilder() {}

    public static GitHubPullRequestProjectCardsFilterBuilder builder() {
        return new GitHubPullRequestProjectCardsFilterBuilder();
    }

    public static GitHubPullRequestProjectCardsFilterBuilder builder(final GitHubPullRequestProjectCardsFilter from) {
        return new GitHubPullRequestProjectCardsFilterBuilder()
                .archivedStates(from.archivedStates());
    }

    public GitHubPullRequestProjectCardsFilterBuilder archivedStates(final List<GitHubProjectCardArchivedState> archivedStates) {
        this.archivedStates = archivedStates;
        return this;
    }

    public GitHubPullRequestProjectCardsFilter build() {
        return new GitHubPullRequestProjectCardsFilter(archivedStates);
    }
}
