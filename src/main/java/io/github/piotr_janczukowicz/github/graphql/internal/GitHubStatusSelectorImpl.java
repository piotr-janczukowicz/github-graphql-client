package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusCheckRollupContextSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusContextSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusState;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubStatusSelectorImpl implements GitHubStatusSelector {

    private final Cursor cursor;

    GitHubStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> combinedContexts(
            final Paging paging, final Function<GitHubStatusCheckRollupContextSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "combinedContexts",
                child -> selection.apply(new GitHubStatusCheckRollupContextSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R commit(final Function<GitHubCommitSelector, R> selection) {
        return cursor.object("commit", child -> selection.apply(new GitHubCommitSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R context(
            final String name, final Function<GitHubStatusContextSelector, R> selection) {
        requireNonNull(name, "name");
        return cursor.object(
                "context",
                child -> selection.apply(new GitHubStatusContextSelectorImpl(child)),
                Argument.of("name", "String!", name));
    }

    @Override
    public <R extends @Nullable Object> List<R> contexts(final Function<GitHubStatusContextSelector, R> selection) {
        return cursor.requiredList("contexts", child -> selection.apply(new GitHubStatusContextSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitHubStatusState state() {
        return cursor.requiredScalar("state", LeafType.ofEnum(GitHubStatusState::of, GitHubStatusState.ERROR));
    }
}
