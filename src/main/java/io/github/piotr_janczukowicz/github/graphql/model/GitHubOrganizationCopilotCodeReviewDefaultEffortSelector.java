package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubOrganizationCopilotCodeReviewDefaultEffortSelector {

    @Nullable GitHubCopilotCodeReviewEffortLevel configured();

    boolean editable();

    GitHubCopilotCodeReviewEffortLevel effective();

    GitHubCopilotCodeReviewEffortLevel githubDefault();

    GitHubOrganizationCopilotCodeReviewPolicyManager managedBy();
}
