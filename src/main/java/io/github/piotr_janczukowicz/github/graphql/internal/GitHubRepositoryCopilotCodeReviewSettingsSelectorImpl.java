package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewEffortLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewSeverityFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCopilotCodeReviewEffortSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCopilotCodeReviewSettingsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRepositoryCopilotCodeReviewSettingsSelectorImpl
        implements GitHubRepositoryCopilotCodeReviewSettingsSelector {

    private final Cursor cursor;

    GitHubRepositoryCopilotCodeReviewSettingsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<GitHubCopilotCodeReviewEffortLevel> availableReviewEfforts() {
        return cursor.requiredScalarList(
                "availableReviewEfforts",
                LeafType.ofEnum(GitHubCopilotCodeReviewEffortLevel::of, GitHubCopilotCodeReviewEffortLevel.ADAPTIVE));
    }

    @Override
    public boolean crossRepoContextEnabled() {
        return cursor.requiredScalar("crossRepoContextEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean customInstructionsEnabled() {
        return cursor.requiredScalar("customInstructionsEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean mcpEnabled() {
        return cursor.requiredScalar("mcpEnabled", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R reviewEffort(
            final Function<GitHubRepositoryCopilotCodeReviewEffortSelector, R> selection) {
        return cursor.requiredObject(
                "reviewEffort",
                child -> selection.apply(new GitHubRepositoryCopilotCodeReviewEffortSelectorImpl(child)));
    }

    @Override
    public GitHubCopilotCodeReviewSeverityFilter severityFilter() {
        return cursor.requiredScalar(
                "severityFilter",
                LeafType.ofEnum(GitHubCopilotCodeReviewSeverityFilter::of, GitHubCopilotCodeReviewSeverityFilter.LOW));
    }
}
