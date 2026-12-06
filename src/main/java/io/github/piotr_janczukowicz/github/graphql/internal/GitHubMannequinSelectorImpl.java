package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubMannequinAvatarUrlFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMannequinAvatarUrlFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMannequinSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubMannequinSelectorImpl implements GitHubMannequinSelector {

    private final Cursor cursor;

    GitHubMannequinSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String avatarUrl(final GitHubMannequinAvatarUrlFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.requiredScalar("avatarUrl", LeafType.STRING, Argument.of("size", "Int", filter.size()));
    }

    @Override
    public String avatarUrl() {
        return avatarUrl(GitHubMannequinAvatarUrlFilterBuilder.builder().build());
    }

    @Override
    public <R extends @Nullable Object> @Nullable R claimant(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("claimant", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public @Nullable String email() {
        return cursor.scalar("email", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String login() {
        return cursor.requiredScalar("login", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
