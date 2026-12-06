package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckAnnotationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckConclusionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckRunIsRequiredFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckRunIsRequiredFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckRunSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckRunStepsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckRunStepsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckStatusState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckStepSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckSuiteSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCheckRunSelectorImpl implements GitHubCheckRunSelector {

    private final Cursor cursor;

    GitHubCheckRunSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> annotations(
            final Paging paging, final Function<GitHubCheckAnnotationSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "annotations",
                child -> selection.apply(new GitHubCheckAnnotationSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> R checkSuite(final Function<GitHubCheckSuiteSelector, R> selection) {
        return cursor.requiredObject("checkSuite", child -> selection.apply(new GitHubCheckSuiteSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant completedAt() {
        return cursor.scalar("completedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable GitHubCheckConclusionState conclusion() {
        return cursor.scalar(
                "conclusion",
                LeafType.ofEnum(GitHubCheckConclusionState::of, GitHubCheckConclusionState.ACTION_REQUIRED));
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R deployment(final Function<GitHubDeploymentSelector, R> selection) {
        return cursor.object("deployment", child -> selection.apply(new GitHubDeploymentSelectorImpl(child)));
    }

    @Override
    public @Nullable String detailsUrl() {
        return cursor.scalar("detailsUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String externalId() {
        return cursor.scalar("externalId", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isRequired(final GitHubCheckRunIsRequiredFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.requiredScalar(
                "isRequired",
                LeafType.BOOLEAN,
                Argument.of("pullRequestId", "ID", filter.pullRequestId()),
                Argument.of("pullRequestNumber", "Int", filter.pullRequestNumber()));
    }

    @Override
    public boolean isRequired() {
        return isRequired(GitHubCheckRunIsRequiredFilterBuilder.builder().build());
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pendingDeploymentRequest(
            final Function<GitHubDeploymentRequestSelector, R> selection) {
        return cursor.object(
                "pendingDeploymentRequest", child -> selection.apply(new GitHubDeploymentRequestSelectorImpl(child)));
    }

    @Override
    public String permalink() {
        return cursor.requiredScalar("permalink", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public @Nullable Instant startedAt() {
        return cursor.scalar("startedAt", LeafType.INSTANT);
    }

    @Override
    public GitHubCheckStatusState status() {
        return cursor.requiredScalar(
                "status", LeafType.ofEnum(GitHubCheckStatusState::of, GitHubCheckStatusState.COMPLETED));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> steps(
            final Paging paging,
            final GitHubCheckRunStepsFilter filter,
            final Function<GitHubCheckStepSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "steps",
                child -> selection.apply(new GitHubCheckStepSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("number", "Int", filter.number()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> steps(
            final Paging paging, final Function<GitHubCheckStepSelector, R> selection) {
        return steps(paging, GitHubCheckRunStepsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String summary() {
        return cursor.scalar("summary", LeafType.STRING);
    }

    @Override
    public @Nullable String text() {
        return cursor.scalar("text", LeafType.STRING);
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
