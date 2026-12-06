package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCopilotCodeReviewSettingsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateRepositoryCopilotCodeReviewSettingsPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateRepositoryCopilotCodeReviewSettingsPayloadSelectorImpl
        implements GitHubUpdateRepositoryCopilotCodeReviewSettingsPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateRepositoryCopilotCodeReviewSettingsPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R settings(
            final Function<GitHubRepositoryCopilotCodeReviewSettingsSelector, R> selection) {
        return cursor.object(
                "settings", child -> selection.apply(new GitHubRepositoryCopilotCodeReviewSettingsSelectorImpl(child)));
    }
}
