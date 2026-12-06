package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRequiredReviewerConfigurationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitHubRequiredReviewerConfigurationSelectorImpl implements GitHubRequiredReviewerConfigurationSelector {

    private final Cursor cursor;

    GitHubRequiredReviewerConfigurationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> filePatterns() {
        return cursor.requiredScalarList("filePatterns", LeafType.STRING);
    }

    @Override
    public int minimumApprovals() {
        return cursor.requiredScalar("minimumApprovals", LeafType.INT);
    }

    @Override
    public String reviewerId() {
        return cursor.requiredScalar("reviewerId", LeafType.STRING);
    }
}
