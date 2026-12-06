package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewEffortLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewDefaultEffortSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewSettingsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubOrganizationCopilotCodeReviewSettingsSelectorImpl
        implements GitHubOrganizationCopilotCodeReviewSettingsSelector {

    private final Cursor cursor;

    GitHubOrganizationCopilotCodeReviewSettingsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<GitHubCopilotCodeReviewEffortLevel> availableReviewEfforts() {
        return cursor.requiredScalarList(
                "availableReviewEfforts",
                LeafType.ofEnum(GitHubCopilotCodeReviewEffortLevel::of, GitHubCopilotCodeReviewEffortLevel.ADAPTIVE));
    }

    @Override
    public <R extends @Nullable Object> R defaultReviewEffort(
            final Function<GitHubOrganizationCopilotCodeReviewDefaultEffortSelector, R> selection) {
        return cursor.requiredObject(
                "defaultReviewEffort",
                child -> selection.apply(new GitHubOrganizationCopilotCodeReviewDefaultEffortSelectorImpl(child)));
    }
}
