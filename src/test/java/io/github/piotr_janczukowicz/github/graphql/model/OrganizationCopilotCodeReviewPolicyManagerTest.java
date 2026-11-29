package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class OrganizationCopilotCodeReviewPolicyManagerTest
        extends AbstractOpenStringEnumTest<OrganizationCopilotCodeReviewPolicyManager> {

    OrganizationCopilotCodeReviewPolicyManagerTest() {
        super(
                OrganizationCopilotCodeReviewPolicyManager.class,
                OrganizationCopilotCodeReviewPolicyManager::of,
                OrganizationCopilotCodeReviewPolicyManager::value,
                "unknown-value",
                OrganizationCopilotCodeReviewPolicyManager.UNRECOGNIZED);
    }
}
