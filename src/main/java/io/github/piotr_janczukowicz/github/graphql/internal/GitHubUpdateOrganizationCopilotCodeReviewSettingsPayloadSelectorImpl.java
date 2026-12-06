package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewSettingsConflict;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewSettingsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateOrganizationCopilotCodeReviewSettingsPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateOrganizationCopilotCodeReviewSettingsPayloadSelectorImpl
        implements GitHubUpdateOrganizationCopilotCodeReviewSettingsPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateOrganizationCopilotCodeReviewSettingsPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public @Nullable GitHubOrganizationCopilotCodeReviewSettingsConflict conflict() {
        return cursor.scalar(
                "conflict",
                LeafType.ofEnum(
                        GitHubOrganizationCopilotCodeReviewSettingsConflict::of,
                        GitHubOrganizationCopilotCodeReviewSettingsConflict.SETTING_NOT_EDITABLE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R settings(
            final Function<GitHubOrganizationCopilotCodeReviewSettingsSelector, R> selection) {
        return cursor.object(
                "settings",
                child -> selection.apply(new GitHubOrganizationCopilotCodeReviewSettingsSelectorImpl(child)));
    }
}
