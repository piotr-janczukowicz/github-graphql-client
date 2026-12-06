package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubClosableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubClosedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCloserSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueStateReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueUpdateIntentSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubClosedEventSelectorImpl implements GitHubClosedEventSelector {

    private final Cursor cursor;

    GitHubClosedEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R actor(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("actor", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R closable(final Function<GitHubClosableSelector, R> selection) {
        return cursor.requiredObject("closable", child -> selection.apply(new GitHubClosableSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R closer(final Function<GitHubCloserSelector, R> selection) {
        return cursor.object("closer", child -> selection.apply(new GitHubCloserSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duplicateOf(
            final Function<GitHubIssueOrPullRequestSelector, R> selection) {
        return cursor.object("duplicateOf", child -> selection.apply(new GitHubIssueOrPullRequestSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R intent(
            final Function<GitHubIssueUpdateIntentSelector, R> selection) {
        return cursor.object("intent", child -> selection.apply(new GitHubIssueUpdateIntentSelectorImpl(child)));
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public @Nullable GitHubIssueStateReason stateReason() {
        return cursor.scalar(
                "stateReason", LeafType.ofEnum(GitHubIssueStateReason::of, GitHubIssueStateReason.COMPLETED));
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
