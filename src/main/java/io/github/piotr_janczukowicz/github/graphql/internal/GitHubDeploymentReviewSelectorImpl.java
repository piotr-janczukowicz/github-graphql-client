package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentReviewSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentReviewState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnvironmentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDeploymentReviewSelectorImpl implements GitHubDeploymentReviewSelector {

    private final Cursor cursor;

    GitHubDeploymentReviewSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String comment() {
        return cursor.requiredScalar("comment", LeafType.STRING);
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> environments(
            final Paging paging, final Function<GitHubEnvironmentSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "environments",
                child -> selection.apply(new GitHubEnvironmentSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitHubDeploymentReviewState state() {
        return cursor.requiredScalar(
                "state", LeafType.ofEnum(GitHubDeploymentReviewState::of, GitHubDeploymentReviewState.APPROVED));
    }

    @Override
    public <R extends @Nullable Object> R user(final Function<GitHubUserSelector, R> selection) {
        return cursor.requiredObject("user", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }
}
