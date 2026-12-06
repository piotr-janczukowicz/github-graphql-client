package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubFileViewedState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPatchStatus;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestChangedFileSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubPullRequestChangedFileSelectorImpl implements GitHubPullRequestChangedFileSelector {

    private final Cursor cursor;

    GitHubPullRequestChangedFileSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int additions() {
        return cursor.requiredScalar("additions", LeafType.INT);
    }

    @Override
    public GitHubPatchStatus changeType() {
        return cursor.requiredScalar("changeType", LeafType.ofEnum(GitHubPatchStatus::of, GitHubPatchStatus.ADDED));
    }

    @Override
    public int deletions() {
        return cursor.requiredScalar("deletions", LeafType.INT);
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public GitHubFileViewedState viewerViewedState() {
        return cursor.requiredScalar(
                "viewerViewedState", LeafType.ofEnum(GitHubFileViewedState::of, GitHubFileViewedState.DISMISSED));
    }
}
