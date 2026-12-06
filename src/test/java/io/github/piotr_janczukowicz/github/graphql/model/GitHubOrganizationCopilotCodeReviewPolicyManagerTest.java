package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrganizationCopilotCodeReviewPolicyManagerTest
        extends AbstractOpenStringEnumTest<GitHubOrganizationCopilotCodeReviewPolicyManager> {

    GitHubOrganizationCopilotCodeReviewPolicyManagerTest() {
        super(
                GitHubOrganizationCopilotCodeReviewPolicyManager.class,
                GitHubOrganizationCopilotCodeReviewPolicyManager::of,
                GitHubOrganizationCopilotCodeReviewPolicyManager::value,
                "unknown-value",
                GitHubOrganizationCopilotCodeReviewPolicyManager.UNRECOGNIZED);
    }
}
