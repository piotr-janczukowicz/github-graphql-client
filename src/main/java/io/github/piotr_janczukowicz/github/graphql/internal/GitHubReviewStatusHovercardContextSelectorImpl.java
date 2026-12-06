package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewDecision;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReviewStatusHovercardContextSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubReviewStatusHovercardContextSelectorImpl implements GitHubReviewStatusHovercardContextSelector {

    private final Cursor cursor;

    GitHubReviewStatusHovercardContextSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String message() {
        return cursor.requiredScalar("message", LeafType.STRING);
    }

    @Override
    public String octicon() {
        return cursor.requiredScalar("octicon", LeafType.STRING);
    }

    @Override
    public @Nullable GitHubPullRequestReviewDecision reviewDecision() {
        return cursor.scalar(
                "reviewDecision",
                LeafType.ofEnum(GitHubPullRequestReviewDecision::of, GitHubPullRequestReviewDecision.APPROVED));
    }
}
