package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelector {

    boolean allowRepositoryCustomization();

    GitHubCopilotCodeReviewRunnerConfiguredBy configuredBy();

    @Nullable String runnerGroupName();

    List<String> runnerLabels();

    GitHubCopilotCodeReviewRunnerType runnerType();
}
