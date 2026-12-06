package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemStatusChangedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectV2ItemStatusChangedEventSelectorImpl implements GitHubProjectV2ItemStatusChangedEventSelector {

    private final Cursor cursor;

    GitHubProjectV2ItemStatusChangedEventSelectorImpl(final Cursor cursor) {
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
    public String previousStatus() {
        return cursor.requiredScalar("previousStatus", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitHubProjectV2Selector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitHubProjectV2SelectorImpl(child)));
    }

    @Override
    public String status() {
        return cursor.requiredScalar("status", LeafType.STRING);
    }

    @Override
    public boolean wasAutomated() {
        return cursor.requiredScalar("wasAutomated", LeafType.BOOLEAN);
    }
}
