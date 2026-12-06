package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewParametersSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubCopilotCodeReviewParametersSelectorImpl implements GitHubCopilotCodeReviewParametersSelector {

    private final Cursor cursor;

    GitHubCopilotCodeReviewParametersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean reviewDraftPullRequests() {
        return cursor.requiredScalar("reviewDraftPullRequests", LeafType.BOOLEAN);
    }

    @Override
    public boolean reviewOnPush() {
        return cursor.requiredScalar("reviewOnPush", LeafType.BOOLEAN);
    }
}
