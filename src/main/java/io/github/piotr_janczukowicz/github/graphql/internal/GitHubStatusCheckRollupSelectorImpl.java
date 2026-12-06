package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusCheckRollupContextSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusCheckRollupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusState;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubStatusCheckRollupSelectorImpl implements GitHubStatusCheckRollupSelector {

    private final Cursor cursor;

    GitHubStatusCheckRollupSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R commit(final Function<GitHubCommitSelector, R> selection) {
        return cursor.object("commit", child -> selection.apply(new GitHubCommitSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> contexts(
            final Paging paging, final Function<GitHubStatusCheckRollupContextSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "contexts",
                child -> selection.apply(new GitHubStatusCheckRollupContextSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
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
