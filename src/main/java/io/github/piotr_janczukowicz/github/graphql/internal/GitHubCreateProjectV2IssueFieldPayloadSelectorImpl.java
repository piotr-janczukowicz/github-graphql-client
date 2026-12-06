package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreateProjectV2IssueFieldPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldConfigurationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCreateProjectV2IssueFieldPayloadSelectorImpl
        implements GitHubCreateProjectV2IssueFieldPayloadSelector {

    private final Cursor cursor;

    GitHubCreateProjectV2IssueFieldPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R projectV2Field(
            final Function<GitHubProjectV2FieldConfigurationSelector, R> selection) {
        return cursor.object(
                "projectV2Field", child -> selection.apply(new GitHubProjectV2FieldConfigurationSelectorImpl(child)));
    }
}
