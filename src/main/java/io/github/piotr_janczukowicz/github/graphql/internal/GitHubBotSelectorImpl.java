package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBotAvatarUrlFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBotAvatarUrlFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBotSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitHubBotSelectorImpl implements GitHubBotSelector {

    private final Cursor cursor;

    GitHubBotSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String avatarUrl(final GitHubBotAvatarUrlFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.requiredScalar("avatarUrl", LeafType.STRING, Argument.of("size", "Int", filter.size()));
    }

    @Override
    public String avatarUrl() {
        return avatarUrl(GitHubBotAvatarUrlFilterBuilder.builder().build());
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
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String login() {
        return cursor.requiredScalar("login", LeafType.STRING);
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
