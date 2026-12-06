package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRenamedTitleEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRenamedTitleSubjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRenamedTitleEventSelectorImpl implements GitHubRenamedTitleEventSelector {

    private final Cursor cursor;

    GitHubRenamedTitleEventSelectorImpl(final Cursor cursor) {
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
    public String currentTitle() {
        return cursor.requiredScalar("currentTitle", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String previousTitle() {
        return cursor.requiredScalar("previousTitle", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R subject(final Function<GitHubRenamedTitleSubjectSelector, R> selection) {
        return cursor.requiredObject(
                "subject", child -> selection.apply(new GitHubRenamedTitleSubjectSelectorImpl(child)));
    }
}
