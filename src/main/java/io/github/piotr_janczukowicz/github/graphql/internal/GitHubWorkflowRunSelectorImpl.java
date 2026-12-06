package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckSuiteSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentReviewSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowRunFileSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowRunSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubWorkflowRunSelectorImpl implements GitHubWorkflowRunSelector {

    private final Cursor cursor;

    GitHubWorkflowRunSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R checkSuite(final Function<GitHubCheckSuiteSelector, R> selection) {
        return cursor.requiredObject("checkSuite", child -> selection.apply(new GitHubCheckSuiteSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> deploymentReviews(
            final Paging paging, final Function<GitHubDeploymentReviewSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "deploymentReviews",
                child -> selection.apply(new GitHubDeploymentReviewSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable String displayTitle() {
        return cursor.scalar("displayTitle", LeafType.STRING);
    }

    @Override
    public String event() {
        return cursor.requiredScalar("event", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R file(final Function<GitHubWorkflowRunFileSelector, R> selection) {
        return cursor.object("file", child -> selection.apply(new GitHubWorkflowRunFileSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pendingDeploymentRequests(
            final Paging paging, final Function<GitHubDeploymentRequestSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "pendingDeploymentRequests",
                child -> selection.apply(new GitHubDeploymentRequestSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public int runAttempt() {
        return cursor.requiredScalar("runAttempt", LeafType.INT);
    }

    @Override
    public int runNumber() {
        return cursor.requiredScalar("runNumber", LeafType.INT);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R workflow(final Function<GitHubWorkflowSelector, R> selection) {
        return cursor.requiredObject("workflow", child -> selection.apply(new GitHubWorkflowSelectorImpl(child)));
    }
}
