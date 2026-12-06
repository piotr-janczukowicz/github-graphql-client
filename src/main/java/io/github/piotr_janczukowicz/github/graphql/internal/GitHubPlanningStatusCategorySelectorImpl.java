package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueStateReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPlanningStatusCategorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubPlanningStatusCategorySelectorImpl implements GitHubPlanningStatusCategorySelector {

    private final Cursor cursor;

    GitHubPlanningStatusCategorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String key() {
        return cursor.requiredScalar("key", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public GitHubIssueState state() {
        return cursor.requiredScalar("state", LeafType.ofEnum(GitHubIssueState::of, GitHubIssueState.CLOSED));
    }

    @Override
    public @Nullable GitHubIssueStateReason stateReason() {
        return cursor.scalar(
                "stateReason", LeafType.ofEnum(GitHubIssueStateReason::of, GitHubIssueStateReason.COMPLETED));
    }
}
