package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubOrganizationCopilotCodeReviewPolicySelector {

    @Nullable GitHubOrganizationCopilotCodeReviewPolicyState configuredState();

    boolean editable();

    GitHubOrganizationCopilotCodeReviewPolicyState effectiveState();

    GitHubOrganizationCopilotCodeReviewPolicyManager managedBy();
}
