package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubOrganizationCopilotCodeReviewSettingsSelector {

    List<GitHubCopilotCodeReviewEffortLevel> availableReviewEfforts();

    <R extends @Nullable Object> R defaultReviewEffort(
            Function<GitHubOrganizationCopilotCodeReviewDefaultEffortSelector, R> selection);
}
