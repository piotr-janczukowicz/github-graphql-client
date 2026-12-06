package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldPullRequestValuePullRequestsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldPullRequestValuePullRequestsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldPullRequestValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectV2ItemFieldPullRequestValueSelectorImpl
        implements GitHubProjectV2ItemFieldPullRequestValueSelector {

    private final Cursor cursor;

    GitHubProjectV2ItemFieldPullRequestValueSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R field(
            final Function<GitHubProjectV2FieldConfigurationSelector, R> selection) {
        return cursor.requiredObject(
                "field", child -> selection.apply(new GitHubProjectV2FieldConfigurationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pullRequests(
            final Paging paging,
            final GitHubProjectV2ItemFieldPullRequestValuePullRequestsFilter filter,
            final Function<GitHubPullRequestSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "pullRequests",
                child -> selection.apply(new GitHubPullRequestSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("orderBy", "PullRequestOrder", filter.orderBy(), GitHubPullRequestOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pullRequests(
            final Paging paging, final Function<GitHubPullRequestSelector, R> selection) {
        return pullRequests(
                paging,
                GitHubProjectV2ItemFieldPullRequestValuePullRequestsFilterBuilder.builder()
                        .build(),
                selection);
    }
}
