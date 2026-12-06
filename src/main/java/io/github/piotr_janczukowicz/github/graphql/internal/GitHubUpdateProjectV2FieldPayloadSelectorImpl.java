package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateProjectV2FieldPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateProjectV2FieldPayloadSelectorImpl implements GitHubUpdateProjectV2FieldPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateProjectV2FieldPayloadSelectorImpl(final Cursor cursor) {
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
