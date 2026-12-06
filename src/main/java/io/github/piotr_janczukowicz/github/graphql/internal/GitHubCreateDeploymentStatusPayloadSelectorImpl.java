package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreateDeploymentStatusPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCreateDeploymentStatusPayloadSelectorImpl implements GitHubCreateDeploymentStatusPayloadSelector {

    private final Cursor cursor;

    GitHubCreateDeploymentStatusPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R deploymentStatus(
            final Function<GitHubDeploymentStatusSelector, R> selection) {
        return cursor.object(
                "deploymentStatus", child -> selection.apply(new GitHubDeploymentStatusSelectorImpl(child)));
    }
}
