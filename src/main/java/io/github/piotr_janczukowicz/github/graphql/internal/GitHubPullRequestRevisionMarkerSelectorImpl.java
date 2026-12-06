package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestRevisionMarkerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPullRequestRevisionMarkerSelectorImpl implements GitHubPullRequestRevisionMarkerSelector {

    private final Cursor cursor;

    GitHubPullRequestRevisionMarkerSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R lastSeenCommit(final Function<GitHubCommitSelector, R> selection) {
        return cursor.requiredObject("lastSeenCommit", child -> selection.apply(new GitHubCommitSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R pullRequest(final Function<GitHubPullRequestSelector, R> selection) {
        return cursor.requiredObject("pullRequest", child -> selection.apply(new GitHubPullRequestSelectorImpl(child)));
    }
}
