package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedPullRequestReviewContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCreatedPullRequestReviewContributionSelectorImpl
        implements GitHubCreatedPullRequestReviewContributionSelector {

    private final Cursor cursor;

    GitHubCreatedPullRequestReviewContributionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean isRestricted() {
        return cursor.requiredScalar("isRestricted", LeafType.BOOLEAN);
    }

    @Override
    public Instant occurredAt() {
        return cursor.requiredScalar("occurredAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R pullRequest(final Function<GitHubPullRequestSelector, R> selection) {
        return cursor.requiredObject("pullRequest", child -> selection.apply(new GitHubPullRequestSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R pullRequestReview(
            final Function<GitHubPullRequestReviewSelector, R> selection) {
        return cursor.requiredObject(
                "pullRequestReview", child -> selection.apply(new GitHubPullRequestReviewSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R user(final Function<GitHubUserSelector, R> selection) {
        return cursor.requiredObject("user", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }
}
