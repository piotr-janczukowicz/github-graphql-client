package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUpdateOrganizationCopilotCodeReviewSettingsPayloadSelector {

    @Nullable String clientMutationId();

    @Nullable GitHubOrganizationCopilotCodeReviewSettingsConflict conflict();

    <R extends @Nullable Object> @Nullable R settings(
            Function<GitHubOrganizationCopilotCodeReviewSettingsSelector, R> selection);
}
