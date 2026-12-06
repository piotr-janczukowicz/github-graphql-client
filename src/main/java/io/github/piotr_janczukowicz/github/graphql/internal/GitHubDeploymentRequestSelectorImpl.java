package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentReviewerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnvironmentSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDeploymentRequestSelectorImpl implements GitHubDeploymentRequestSelector {

    private final Cursor cursor;

    GitHubDeploymentRequestSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean currentUserCanApprove() {
        return cursor.requiredScalar("currentUserCanApprove", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R environment(final Function<GitHubEnvironmentSelector, R> selection) {
        return cursor.requiredObject("environment", child -> selection.apply(new GitHubEnvironmentSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reviewers(
            final Paging paging, final Function<GitHubDeploymentReviewerSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "reviewers",
                child -> selection.apply(new GitHubDeploymentReviewerSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public int waitTimer() {
        return cursor.requiredScalar("waitTimer", LeafType.INT);
    }

    @Override
    public @Nullable Instant waitTimerStartedAt() {
        return cursor.scalar("waitTimerStartedAt", LeafType.INSTANT);
    }
}
