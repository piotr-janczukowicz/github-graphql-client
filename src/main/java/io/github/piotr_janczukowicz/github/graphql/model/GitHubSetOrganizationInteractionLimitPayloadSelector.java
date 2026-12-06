package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubSetOrganizationInteractionLimitPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R organization(Function<GitHubOrganizationSelector, R> selection);
}
