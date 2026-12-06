package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentEnvironmentChangedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDeploymentEnvironmentChangedEventSelectorImpl
        implements GitHubDeploymentEnvironmentChangedEventSelector {

    private final Cursor cursor;

    GitHubDeploymentEnvironmentChangedEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R actor(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("actor", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R deploymentStatus(
            final Function<GitHubDeploymentStatusSelector, R> selection) {
        return cursor.requiredObject(
                "deploymentStatus", child -> selection.apply(new GitHubDeploymentStatusSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R pullRequest(final Function<GitHubPullRequestSelector, R> selection) {
        return cursor.requiredObject("pullRequest", child -> selection.apply(new GitHubPullRequestSelectorImpl(child)));
    }
}
