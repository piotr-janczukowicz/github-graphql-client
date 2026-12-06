package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionContent;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionGroupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubReactionGroupSelectorImpl implements GitHubReactionGroupSelector {

    private final Cursor cursor;

    GitHubReactionGroupSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitHubReactionContent content() {
        return cursor.requiredScalar(
                "content", LeafType.ofEnum(GitHubReactionContent::of, GitHubReactionContent.CONFUSED));
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reactors(
            final Paging paging, final Function<GitHubReactorSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "reactors",
                child -> selection.apply(new GitHubReactorSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> R subject(final Function<GitHubReactableSelector, R> selection) {
        return cursor.requiredObject("subject", child -> selection.apply(new GitHubReactableSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> users(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "users",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public boolean viewerHasReacted() {
        return cursor.requiredScalar("viewerHasReacted", LeafType.BOOLEAN);
    }
}
