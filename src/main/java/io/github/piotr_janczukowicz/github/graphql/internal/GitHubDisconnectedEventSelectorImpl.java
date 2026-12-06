package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDisconnectedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReferencedSubjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDisconnectedEventSelectorImpl implements GitHubDisconnectedEventSelector {

    private final Cursor cursor;

    GitHubDisconnectedEventSelectorImpl(final Cursor cursor) {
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
    public boolean isCrossRepository() {
        return cursor.requiredScalar("isCrossRepository", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R source(final Function<GitHubReferencedSubjectSelector, R> selection) {
        return cursor.requiredObject(
                "source", child -> selection.apply(new GitHubReferencedSubjectSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R subject(final Function<GitHubReferencedSubjectSelector, R> selection) {
        return cursor.requiredObject(
                "subject", child -> selection.apply(new GitHubReferencedSubjectSelectorImpl(child)));
    }
}
