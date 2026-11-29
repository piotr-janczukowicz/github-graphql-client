package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface UpdateOrganizationCopilotCodeReviewRunnerConfigurationPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R runnerConfiguration(
            Function<OrganizationCopilotCodeReviewRunnerConfigurationSelector, R> selection);
}
