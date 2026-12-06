package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPlanFeaturesSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubRepositoryPlanFeaturesSelectorImpl implements GitHubRepositoryPlanFeaturesSelector {

    private final Cursor cursor;

    GitHubRepositoryPlanFeaturesSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean codeowners() {
        return cursor.requiredScalar("codeowners", LeafType.BOOLEAN);
    }

    @Override
    public boolean draftPullRequests() {
        return cursor.requiredScalar("draftPullRequests", LeafType.BOOLEAN);
    }

    @Override
    public int maximumAssignees() {
        return cursor.requiredScalar("maximumAssignees", LeafType.INT);
    }

    @Override
    public int maximumManualReviewRequests() {
        return cursor.requiredScalar("maximumManualReviewRequests", LeafType.INT);
    }

    @Override
    public boolean teamReviewRequests() {
        return cursor.requiredScalar("teamReviewRequests", LeafType.BOOLEAN);
    }
}
