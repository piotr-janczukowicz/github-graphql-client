package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDependabotUpdateErrorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDependabotUpdateSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDependabotUpdateSelectorImpl implements GitHubDependabotUpdateSelector {

    private final Cursor cursor;

    GitHubDependabotUpdateSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R error(
            final Function<GitHubDependabotUpdateErrorSelector, R> selection) {
        return cursor.object("error", child -> selection.apply(new GitHubDependabotUpdateErrorSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pullRequest(
            final Function<GitHubPullRequestSelector, R> selection) {
        return cursor.object("pullRequest", child -> selection.apply(new GitHubPullRequestSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }
}
