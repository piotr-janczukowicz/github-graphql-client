package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitContributionOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitContributionsByRepositoryContributionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitContributionsByRepositoryContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitContributionsByRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedCommitContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCommitContributionsByRepositorySelectorImpl implements GitHubCommitContributionsByRepositorySelector {

    private final Cursor cursor;

    GitHubCommitContributionsByRepositorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> contributions(
            final Paging paging,
            final GitHubCommitContributionsByRepositoryContributionsFilter filter,
            final Function<GitHubCreatedCommitContributionSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "contributions",
                child -> selection.apply(new GitHubCreatedCommitContributionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "orderBy",
                        "CommitContributionOrder",
                        filter.orderBy(),
                        GitHubCommitContributionOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> contributions(
            final Paging paging, final Function<GitHubCreatedCommitContributionSelector, R> selection) {
        return contributions(
                paging,
                GitHubCommitContributionsByRepositoryContributionsFilterBuilder.builder()
                        .build(),
                selection);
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
}
