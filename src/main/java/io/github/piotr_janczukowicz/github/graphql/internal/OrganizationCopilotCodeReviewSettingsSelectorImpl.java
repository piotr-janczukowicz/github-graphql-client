package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.CopilotCodeReviewEffortLevel;
import io.github.piotr_janczukowicz.github.graphql.model.OrganizationCopilotCodeReviewDefaultEffortSelector;
import io.github.piotr_janczukowicz.github.graphql.model.OrganizationCopilotCodeReviewSettingsSelector;
import java.util.List;
import java.util.function.Function;

final class OrganizationCopilotCodeReviewSettingsSelectorImpl implements OrganizationCopilotCodeReviewSettingsSelector {

    private final Cursor cursor;

    OrganizationCopilotCodeReviewSettingsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<CopilotCodeReviewEffortLevel> availableReviewEfforts() {
        return cursor.scalarListRequired(
                "availableReviewEfforts",
                ScalarType.enumeration(CopilotCodeReviewEffortLevel::of, CopilotCodeReviewEffortLevel.ADAPTIVE));
    }

    @Override
    public <R> R defaultReviewEffort(final Function<OrganizationCopilotCodeReviewDefaultEffortSelector, R> selection) {
        return cursor.objectRequired(
                "defaultReviewEffort",
                child -> selection.apply(new OrganizationCopilotCodeReviewDefaultEffortSelectorImpl(child)));
    }
}
