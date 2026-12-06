package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedPullRequestReviewContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewContributionsByRepositoryContributionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewContributionsByRepositoryContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewContributionsByRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPullRequestReviewContributionsByRepositorySelectorImpl
        implements GitHubPullRequestReviewContributionsByRepositorySelector {

    private final Cursor cursor;

    GitHubPullRequestReviewContributionsByRepositorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> contributions(
            final Paging paging,
            final GitHubPullRequestReviewContributionsByRepositoryContributionsFilter filter,
            final Function<GitHubCreatedPullRequestReviewContributionSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "contributions",
                child -> selection.apply(new GitHubCreatedPullRequestReviewContributionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("orderBy", "ContributionOrder", filter.orderBy(), GitHubContributionOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> contributions(
            final Paging paging, final Function<GitHubCreatedPullRequestReviewContributionSelector, R> selection) {
        return contributions(
                paging,
                GitHubPullRequestReviewContributionsByRepositoryContributionsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }
}
