package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserBlockDuration;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserBlockedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUserBlockedEventSelectorImpl implements GitHubUserBlockedEventSelector {

    private final Cursor cursor;

    GitHubUserBlockedEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R actor(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("actor", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public GitHubUserBlockDuration blockDuration() {
        return cursor.requiredScalar(
                "blockDuration", LeafType.ofEnum(GitHubUserBlockDuration::of, GitHubUserBlockDuration.ONE_DAY));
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
    public <R extends @Nullable Object> @Nullable R subject(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("subject", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }
}
