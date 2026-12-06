package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubCreateAttributionInvitationPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R owner(Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R source(Function<GitHubClaimableSelector, R> selection);

    <R extends @Nullable Object> @Nullable R target(Function<GitHubClaimableSelector, R> selection);
}
