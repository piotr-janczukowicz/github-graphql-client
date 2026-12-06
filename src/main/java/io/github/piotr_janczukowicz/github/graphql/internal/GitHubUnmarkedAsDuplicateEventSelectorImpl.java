package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUnmarkedAsDuplicateEventSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUnmarkedAsDuplicateEventSelectorImpl implements GitHubUnmarkedAsDuplicateEventSelector {

    private final Cursor cursor;

    GitHubUnmarkedAsDuplicateEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R actor(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("actor", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R canonical(
            final Function<GitHubIssueOrPullRequestSelector, R> selection) {
        return cursor.object("canonical", child -> selection.apply(new GitHubIssueOrPullRequestSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duplicate(
            final Function<GitHubIssueOrPullRequestSelector, R> selection) {
        return cursor.object("duplicate", child -> selection.apply(new GitHubIssueOrPullRequestSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isCrossRepository() {
        return cursor.requiredScalar("isCrossRepository", LeafType.BOOLEAN);
    }
}
