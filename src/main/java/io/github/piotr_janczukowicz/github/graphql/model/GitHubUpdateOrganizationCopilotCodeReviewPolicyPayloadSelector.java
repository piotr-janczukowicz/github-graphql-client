package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUpdateOrganizationCopilotCodeReviewPolicyPayloadSelector {

    @Nullable String clientMutationId();

    @Nullable GitHubOrganizationCopilotCodeReviewPolicyConflict conflict();

    <R extends @Nullable Object> @Nullable R policy(
            Function<GitHubOrganizationCopilotCodeReviewPolicySelector, R> selection);
}
