package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubOrganizationsHovercardContextSelector {

    String message();

    String octicon();

    <R extends @Nullable Object> Connection<R> relevantOrganizations(
            Paging paging,
            GitHubOrganizationsHovercardContextRelevantOrganizationsFilter filter,
            Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> relevantOrganizations(
            Paging paging, Function<GitHubOrganizationSelector, R> selection);

    int totalOrganizationCount();
}
