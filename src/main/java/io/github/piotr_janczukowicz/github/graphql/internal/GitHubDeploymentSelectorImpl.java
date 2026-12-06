package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDeploymentSelectorImpl implements GitHubDeploymentSelector {

    private final Cursor cursor;

    GitHubDeploymentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R commit(final Function<GitHubCommitSelector, R> selection) {
        return cursor.object("commit", child -> selection.apply(new GitHubCommitSelectorImpl(child)));
    }

    @Override
    public String commitOid() {
        return cursor.requiredScalar("commitOid", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R creator(final Function<GitHubActorSelector, R> selection) {
        return cursor.requiredObject("creator", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String environment() {
        return cursor.scalar("environment", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String latestEnvironment() {
        return cursor.scalar("latestEnvironment", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R latestStatus(
            final Function<GitHubDeploymentStatusSelector, R> selection) {
        return cursor.object("latestStatus", child -> selection.apply(new GitHubDeploymentStatusSelectorImpl(child)));
    }

    @Override
    public @Nullable String originalEnvironment() {
        return cursor.scalar("originalEnvironment", LeafType.STRING);
    }

    @Override
    public @Nullable String payload() {
        return cursor.scalar("payload", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ref(final Function<GitHubRefSelector, R> selection) {
        return cursor.object("ref", child -> selection.apply(new GitHubRefSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public @Nullable GitHubDeploymentState state() {
        return cursor.scalar("state", LeafType.ofEnum(GitHubDeploymentState::of, GitHubDeploymentState.ABANDONED));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> statuses(
            final Paging paging, final Function<GitHubDeploymentStatusSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "statuses",
                child -> selection.apply(new GitHubDeploymentStatusSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable String task() {
        return cursor.scalar("task", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
