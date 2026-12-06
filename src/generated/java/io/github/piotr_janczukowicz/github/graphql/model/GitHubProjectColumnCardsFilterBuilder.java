package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubProjectColumnCardsFilterBuilder {

    private List<GitHubProjectCardArchivedState> archivedStates;

    private GitHubProjectColumnCardsFilterBuilder() {}

    public static GitHubProjectColumnCardsFilterBuilder builder() {
        return new GitHubProjectColumnCardsFilterBuilder();
    }

    public static GitHubProjectColumnCardsFilterBuilder builder(final GitHubProjectColumnCardsFilter from) {
        return new GitHubProjectColumnCardsFilterBuilder()
                .archivedStates(from.archivedStates());
    }

    public GitHubProjectColumnCardsFilterBuilder archivedStates(final List<GitHubProjectCardArchivedState> archivedStates) {
        this.archivedStates = archivedStates;
        return this;
    }

    public GitHubProjectColumnCardsFilter build() {
        return new GitHubProjectColumnCardsFilter(archivedStates);
    }
}
