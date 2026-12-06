package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreateDeploymentPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCreateDeploymentPayloadSelectorImpl implements GitHubCreateDeploymentPayloadSelector {

    private final Cursor cursor;

    GitHubCreateDeploymentPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean autoMerged() {
        return cursor.scalar("autoMerged", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R deployment(final Function<GitHubDeploymentSelector, R> selection) {
        return cursor.object("deployment", child -> selection.apply(new GitHubDeploymentSelectorImpl(child)));
    }
}
