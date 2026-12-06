package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueGroupingStrategy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueMergeMethod;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueParametersSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubMergeQueueParametersSelectorImpl implements GitHubMergeQueueParametersSelector {

    private final Cursor cursor;

    GitHubMergeQueueParametersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int checkResponseTimeoutMinutes() {
        return cursor.requiredScalar("checkResponseTimeoutMinutes", LeafType.INT);
    }

    @Override
    public GitHubMergeQueueGroupingStrategy groupingStrategy() {
        return cursor.requiredScalar(
                "groupingStrategy",
                LeafType.ofEnum(GitHubMergeQueueGroupingStrategy::of, GitHubMergeQueueGroupingStrategy.ALLGREEN));
    }

    @Override
    public int maxEntriesToBuild() {
        return cursor.requiredScalar("maxEntriesToBuild", LeafType.INT);
    }

    @Override
    public int maxEntriesToMerge() {
        return cursor.requiredScalar("maxEntriesToMerge", LeafType.INT);
    }

    @Override
    public GitHubMergeQueueMergeMethod mergeMethod() {
        return cursor.requiredScalar(
                "mergeMethod", LeafType.ofEnum(GitHubMergeQueueMergeMethod::of, GitHubMergeQueueMergeMethod.MERGE));
    }

    @Override
    public int minEntriesToMerge() {
        return cursor.requiredScalar("minEntriesToMerge", LeafType.INT);
    }

    @Override
    public int minEntriesToMergeWaitMinutes() {
        return cursor.requiredScalar("minEntriesToMergeWaitMinutes", LeafType.INT);
    }
}
