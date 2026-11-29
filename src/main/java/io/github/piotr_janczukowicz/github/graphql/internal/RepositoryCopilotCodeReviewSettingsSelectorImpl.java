package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.CopilotCodeReviewEffortLevel;
import io.github.piotr_janczukowicz.github.graphql.model.CopilotCodeReviewSeverityFilter;
import io.github.piotr_janczukowicz.github.graphql.model.RepositoryCopilotCodeReviewEffortSelector;
import io.github.piotr_janczukowicz.github.graphql.model.RepositoryCopilotCodeReviewSettingsSelector;
import java.util.List;
import java.util.function.Function;

final class RepositoryCopilotCodeReviewSettingsSelectorImpl implements RepositoryCopilotCodeReviewSettingsSelector {

    private final Cursor cursor;

    RepositoryCopilotCodeReviewSettingsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<CopilotCodeReviewEffortLevel> availableReviewEfforts() {
        return cursor.scalarListRequired(
                "availableReviewEfforts",
                ScalarType.enumeration(CopilotCodeReviewEffortLevel::of, CopilotCodeReviewEffortLevel.ADAPTIVE));
    }

    @Override
    public boolean crossRepoContextEnabled() {
        return cursor.getRequired("crossRepoContextEnabled", ScalarType.BOOLEAN);
    }

    @Override
    public boolean customInstructionsEnabled() {
        return cursor.getRequired("customInstructionsEnabled", ScalarType.BOOLEAN);
    }

    @Override
    public boolean mcpEnabled() {
        return cursor.getRequired("mcpEnabled", ScalarType.BOOLEAN);
    }

    @Override
    public <R> R reviewEffort(final Function<RepositoryCopilotCodeReviewEffortSelector, R> selection) {
        return cursor.objectRequired(
                "reviewEffort", child -> selection.apply(new RepositoryCopilotCodeReviewEffortSelectorImpl(child)));
    }

    @Override
    public CopilotCodeReviewSeverityFilter severityFilter() {
        return cursor.getRequired(
                "severityFilter",
                ScalarType.enumeration(CopilotCodeReviewSeverityFilter::of, CopilotCodeReviewSeverityFilter.LOW));
    }
}
