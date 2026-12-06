package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubComparisonSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubComparisonStatus;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitObjectSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubComparisonSelectorImpl implements GitHubComparisonSelector {

    private final Cursor cursor;

    GitHubComparisonSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int aheadBy() {
        return cursor.requiredScalar("aheadBy", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R baseTarget(final Function<GitHubGitObjectSelector, R> selection) {
        return cursor.requiredObject("baseTarget", child -> selection.apply(new GitHubGitObjectSelectorImpl(child)));
    }

    @Override
    public int behindBy() {
        return cursor.requiredScalar("behindBy", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> commits(
            final Paging paging, final Function<GitHubCommitSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "commits",
                child -> selection.apply(new GitHubCommitSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> R headTarget(final Function<GitHubGitObjectSelector, R> selection) {
        return cursor.requiredObject("headTarget", child -> selection.apply(new GitHubGitObjectSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitHubComparisonStatus status() {
        return cursor.requiredScalar(
                "status", LeafType.ofEnum(GitHubComparisonStatus::of, GitHubComparisonStatus.AHEAD));
    }
}
