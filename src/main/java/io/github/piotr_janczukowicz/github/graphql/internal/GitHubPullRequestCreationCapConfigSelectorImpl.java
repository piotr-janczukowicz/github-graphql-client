package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestCreationCapConfigSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPullRequestCreationCapConfigSelectorImpl implements GitHubPullRequestCreationCapConfigSelector {

    private final Cursor cursor;

    GitHubPullRequestCreationCapConfigSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> bypassedUsers(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "bypassedUsers",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
