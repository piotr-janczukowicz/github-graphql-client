package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentStatusState;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDeploymentStatusSelectorImpl implements GitHubDeploymentStatusSelector {

    private final Cursor cursor;

    GitHubDeploymentStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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
    public <R extends @Nullable Object> R deployment(final Function<GitHubDeploymentSelector, R> selection) {
        return cursor.requiredObject("deployment", child -> selection.apply(new GitHubDeploymentSelectorImpl(child)));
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
    public @Nullable String environmentUrl() {
        return cursor.scalar("environmentUrl", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String logUrl() {
        return cursor.scalar("logUrl", LeafType.STRING);
    }

    @Override
    public GitHubDeploymentStatusState state() {
        return cursor.requiredScalar(
                "state", LeafType.ofEnum(GitHubDeploymentStatusState::of, GitHubDeploymentStatusState.ERROR));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
