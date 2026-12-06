package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRemoveEnterpriseOrganizationPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R enterprise(Function<GitHubEnterpriseSelector, R> selection);

    <R extends @Nullable Object> @Nullable R organization(Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R viewer(Function<GitHubUserSelector, R> selection);
}
