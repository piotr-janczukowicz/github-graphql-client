package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrganizationCopilotCodeReviewPolicyConflictTest
        extends AbstractOpenStringEnumTest<GitHubOrganizationCopilotCodeReviewPolicyConflict> {

    GitHubOrganizationCopilotCodeReviewPolicyConflictTest() {
        super(
                GitHubOrganizationCopilotCodeReviewPolicyConflict.class,
                GitHubOrganizationCopilotCodeReviewPolicyConflict::of,
                GitHubOrganizationCopilotCodeReviewPolicyConflict::value,
                "unknown-value",
                GitHubOrganizationCopilotCodeReviewPolicyConflict.UNRECOGNIZED);
    }
}
