package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueMergingStrategy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestMergeMethod;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubMergeQueueConfigurationSelectorImpl implements GitHubMergeQueueConfigurationSelector {

    private final Cursor cursor;

    GitHubMergeQueueConfigurationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer checkResponseTimeout() {
        return cursor.scalar("checkResponseTimeout", LeafType.INT);
    }

    @Override
    public @Nullable Integer maximumEntriesToBuild() {
        return cursor.scalar("maximumEntriesToBuild", LeafType.INT);
    }

    @Override
    public @Nullable Integer maximumEntriesToMerge() {
        return cursor.scalar("maximumEntriesToMerge", LeafType.INT);
    }

    @Override
    public @Nullable GitHubPullRequestMergeMethod mergeMethod() {
        return cursor.scalar(
                "mergeMethod", LeafType.ofEnum(GitHubPullRequestMergeMethod::of, GitHubPullRequestMergeMethod.MERGE));
    }

    @Override
    public @Nullable GitHubMergeQueueMergingStrategy mergingStrategy() {
        return cursor.scalar(
                "mergingStrategy",
                LeafType.ofEnum(GitHubMergeQueueMergingStrategy::of, GitHubMergeQueueMergingStrategy.ALLGREEN));
    }

    @Override
    public @Nullable Integer minimumEntriesToMerge() {
        return cursor.scalar("minimumEntriesToMerge", LeafType.INT);
    }

    @Override
    public @Nullable Integer minimumEntriesToMergeWaitTime() {
        return cursor.scalar("minimumEntriesToMergeWaitTime", LeafType.INT);
    }
}
