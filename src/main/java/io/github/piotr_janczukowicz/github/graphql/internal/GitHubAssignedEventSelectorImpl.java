package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAssignableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAssignedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAssigneeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueUpdateIntentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubAssignedEventSelectorImpl implements GitHubAssignedEventSelector {

    private final Cursor cursor;

    GitHubAssignedEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R actor(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("actor", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R assignable(final Function<GitHubAssignableSelector, R> selection) {
        return cursor.requiredObject("assignable", child -> selection.apply(new GitHubAssignableSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R assignee(final Function<GitHubAssigneeSelector, R> selection) {
        return cursor.object("assignee", child -> selection.apply(new GitHubAssigneeSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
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

    @Deprecated
    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }
}
