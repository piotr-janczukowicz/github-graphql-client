package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubIssueProjectCardsFilterBuilder {

    private List<GitHubProjectCardArchivedState> archivedStates;

    private GitHubIssueProjectCardsFilterBuilder() {}

    public static GitHubIssueProjectCardsFilterBuilder builder() {
        return new GitHubIssueProjectCardsFilterBuilder();
    }

    public static GitHubIssueProjectCardsFilterBuilder builder(final GitHubIssueProjectCardsFilter from) {
        return new GitHubIssueProjectCardsFilterBuilder()
                .archivedStates(from.archivedStates());
    }

    public GitHubIssueProjectCardsFilterBuilder archivedStates(final List<GitHubProjectCardArchivedState> archivedStates) {
        this.archivedStates = archivedStates;
        return this;
    }

    public GitHubIssueProjectCardsFilter build() {
        return new GitHubIssueProjectCardsFilter(archivedStates);
    }
}
