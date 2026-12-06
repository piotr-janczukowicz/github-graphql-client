package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInteractionAbilitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInteractionLimit;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInteractionLimitOrigin;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitHubRepositoryInteractionAbilitySelectorImpl implements GitHubRepositoryInteractionAbilitySelector {

    private final Cursor cursor;

    GitHubRepositoryInteractionAbilitySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant expiresAt() {
        return cursor.scalar("expiresAt", LeafType.INSTANT);
    }

    @Override
    public GitHubRepositoryInteractionLimit limit() {
        return cursor.requiredScalar(
                "limit",
                LeafType.ofEnum(
                        GitHubRepositoryInteractionLimit::of, GitHubRepositoryInteractionLimit.COLLABORATORS_ONLY));
    }

    @Override
    public GitHubRepositoryInteractionLimitOrigin origin() {
        return cursor.requiredScalar(
                "origin",
                LeafType.ofEnum(
                        GitHubRepositoryInteractionLimitOrigin::of,
                        GitHubRepositoryInteractionLimitOrigin.ORGANIZATION));
    }
}
