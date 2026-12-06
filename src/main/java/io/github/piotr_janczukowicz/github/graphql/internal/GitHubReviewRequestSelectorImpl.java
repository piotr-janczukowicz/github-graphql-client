package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRequestedReviewerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReviewRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubReviewRequestSelectorImpl implements GitHubReviewRequestSelector {

    private final Cursor cursor;

    GitHubReviewRequestSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean asCodeOwner() {
        return cursor.requiredScalar("asCodeOwner", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R pullRequest(final Function<GitHubPullRequestSelector, R> selection) {
        return cursor.requiredObject("pullRequest", child -> selection.apply(new GitHubPullRequestSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R requestedReviewer(
            final Function<GitHubRequestedReviewerSelector, R> selection) {
        return cursor.object(
                "requestedReviewer", child -> selection.apply(new GitHubRequestedReviewerSelectorImpl(child)));
    }
}
