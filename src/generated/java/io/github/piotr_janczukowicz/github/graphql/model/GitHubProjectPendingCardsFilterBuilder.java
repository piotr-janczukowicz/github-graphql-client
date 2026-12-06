package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubProjectPendingCardsFilterBuilder {

    private List<GitHubProjectCardArchivedState> archivedStates;

    private GitHubProjectPendingCardsFilterBuilder() {}

    public static GitHubProjectPendingCardsFilterBuilder builder() {
        return new GitHubProjectPendingCardsFilterBuilder();
    }

    public static GitHubProjectPendingCardsFilterBuilder builder(final GitHubProjectPendingCardsFilter from) {
        return new GitHubProjectPendingCardsFilterBuilder()
                .archivedStates(from.archivedStates());
    }

    public GitHubProjectPendingCardsFilterBuilder archivedStates(final List<GitHubProjectCardArchivedState> archivedStates) {
        this.archivedStates = archivedStates;
        return this;
    }

    public GitHubProjectPendingCardsFilter build() {
        return new GitHubProjectPendingCardsFilter(archivedStates);
    }
}
