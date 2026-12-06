package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusContextAvatarUrlFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusContextAvatarUrlFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusContextIsRequiredFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusContextIsRequiredFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusContextSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusState;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubStatusContextSelectorImpl implements GitHubStatusContextSelector {

    private final Cursor cursor;

    GitHubStatusContextSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String avatarUrl(final GitHubStatusContextAvatarUrlFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar("avatarUrl", LeafType.STRING, Argument.of("size", "Int", filter.size()));
    }

    @Override
    public @Nullable String avatarUrl() {
        return avatarUrl(GitHubStatusContextAvatarUrlFilterBuilder.builder().build());
    }

    @Override
    public <R extends @Nullable Object> @Nullable R commit(final Function<GitHubCommitSelector, R> selection) {
        return cursor.object("commit", child -> selection.apply(new GitHubCommitSelectorImpl(child)));
    }

    @Override
    public String context() {
        return cursor.requiredScalar("context", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R creator(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("creator", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isRequired(final GitHubStatusContextIsRequiredFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.requiredScalar(
                "isRequired",
                LeafType.BOOLEAN,
                Argument.of("pullRequestId", "ID", filter.pullRequestId()),
                Argument.of("pullRequestNumber", "Int", filter.pullRequestNumber()));
    }

    @Override
    public boolean isRequired() {
        return isRequired(GitHubStatusContextIsRequiredFilterBuilder.builder().build());
    }

    @Override
    public GitHubStatusState state() {
        return cursor.requiredScalar("state", LeafType.ofEnum(GitHubStatusState::of, GitHubStatusState.ERROR));
    }

    @Override
    public @Nullable String targetUrl() {
        return cursor.scalar("targetUrl", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
