package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class OrganizationCopilotCodeReviewPolicyConflictTest
        extends AbstractOpenStringEnumTest<OrganizationCopilotCodeReviewPolicyConflict> {

    OrganizationCopilotCodeReviewPolicyConflictTest() {
        super(
                OrganizationCopilotCodeReviewPolicyConflict.class,
                OrganizationCopilotCodeReviewPolicyConflict::of,
                OrganizationCopilotCodeReviewPolicyConflict::value,
                "unknown-value",
                OrganizationCopilotCodeReviewPolicyConflict.UNRECOGNIZED);
    }
}
