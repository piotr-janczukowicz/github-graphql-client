package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedIssueContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueContributionsByRepositoryContributionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueContributionsByRepositoryContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueContributionsByRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubIssueContributionsByRepositorySelectorImpl implements GitHubIssueContributionsByRepositorySelector {

    private final Cursor cursor;

    GitHubIssueContributionsByRepositorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> contributions(
            final Paging paging,
            final GitHubIssueContributionsByRepositoryContributionsFilter filter,
            final Function<GitHubCreatedIssueContributionSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "contributions",
                child -> selection.apply(new GitHubCreatedIssueContributionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("orderBy", "ContributionOrder", filter.orderBy(), GitHubContributionOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> contributions(
            final Paging paging, final Function<GitHubCreatedIssueContributionSelector, R> selection) {
        return contributions(
                paging,
                GitHubIssueContributionsByRepositoryContributionsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }
}
