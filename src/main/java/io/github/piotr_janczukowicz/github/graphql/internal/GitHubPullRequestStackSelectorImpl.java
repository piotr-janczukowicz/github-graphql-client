package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestStackEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestStackSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPullRequestStackSelectorImpl implements GitHubPullRequestStackSelector {

    private final Cursor cursor;

    GitHubPullRequestStackSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String baseRefName() {
        return cursor.requiredScalar("baseRefName", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> entries(
            final Paging paging, final Function<GitHubPullRequestStackEntrySelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "entries",
                child -> selection.apply(new GitHubPullRequestStackEntrySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public int number() {
        return cursor.requiredScalar("number", LeafType.INT);
    }

    @Override
    public int size() {
        return cursor.requiredScalar("size", LeafType.INT);
    }
}
