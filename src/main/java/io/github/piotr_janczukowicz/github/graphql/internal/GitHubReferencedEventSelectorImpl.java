package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReferencedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReferencedSubjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubReferencedEventSelectorImpl implements GitHubReferencedEventSelector {

    private final Cursor cursor;

    GitHubReferencedEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R actor(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("actor", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R commit(final Function<GitHubCommitSelector, R> selection) {
        return cursor.object("commit", child -> selection.apply(new GitHubCommitSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R commitRepository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject(
                "commitRepository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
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
    public boolean isDirectReference() {
        return cursor.requiredScalar("isDirectReference", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R subject(final Function<GitHubReferencedSubjectSelector, R> selection) {
        return cursor.requiredObject(
                "subject", child -> selection.apply(new GitHubReferencedSubjectSelectorImpl(child)));
    }
}
