package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.CopilotCodeReviewEffortLevel;
import io.github.piotr_janczukowicz.github.graphql.model.RepositoryCopilotCodeReviewEffortSelector;
import org.jspecify.annotations.Nullable;

final class RepositoryCopilotCodeReviewEffortSelectorImpl implements RepositoryCopilotCodeReviewEffortSelector {

    private final Cursor cursor;

    RepositoryCopilotCodeReviewEffortSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable CopilotCodeReviewEffortLevel configured() {
        return cursor.get(
                "configured",
                ScalarType.enumeration(CopilotCodeReviewEffortLevel::of, CopilotCodeReviewEffortLevel.ADAPTIVE));
    }

    @Override
    public CopilotCodeReviewEffortLevel effective() {
        return cursor.getRequired(
                "effective",
                ScalarType.enumeration(CopilotCodeReviewEffortLevel::of, CopilotCodeReviewEffortLevel.ADAPTIVE));
    }
}
