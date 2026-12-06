package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueUpdateIntentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUnlabeledEventSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUnlabeledEventSelectorImpl implements GitHubUnlabeledEventSelector {

    private final Cursor cursor;

    GitHubUnlabeledEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R actor(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("actor", child -> selection.apply(new GitHubActorSelectorImpl(child)));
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

    @Override
    public <R extends @Nullable Object> R label(final Function<GitHubLabelSelector, R> selection) {
        return cursor.requiredObject("label", child -> selection.apply(new GitHubLabelSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R labelable(final Function<GitHubLabelableSelector, R> selection) {
        return cursor.requiredObject("labelable", child -> selection.apply(new GitHubLabelableSelectorImpl(child)));
    }
}
