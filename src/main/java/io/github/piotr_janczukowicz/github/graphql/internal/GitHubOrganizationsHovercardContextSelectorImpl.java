package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationsHovercardContextRelevantOrganizationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationsHovercardContextRelevantOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationsHovercardContextSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubOrganizationsHovercardContextSelectorImpl implements GitHubOrganizationsHovercardContextSelector {

    private final Cursor cursor;

    GitHubOrganizationsHovercardContextSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> Connection<R> relevantOrganizations(
            final Paging paging,
            final GitHubOrganizationsHovercardContextRelevantOrganizationsFilter filter,
            final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "relevantOrganizations",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("orderBy", "OrganizationOrder", filter.orderBy(), GitHubOrganizationOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> relevantOrganizations(
            final Paging paging, final Function<GitHubOrganizationSelector, R> selection) {
        return relevantOrganizations(
                paging,
                GitHubOrganizationsHovercardContextRelevantOrganizationsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public int totalOrganizationCount() {
        return cursor.requiredScalar("totalOrganizationCount", LeafType.INT);
    }
}
