package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class OrganizationCopilotCodeReviewSettingsConflictTest
        extends AbstractOpenStringEnumTest<OrganizationCopilotCodeReviewSettingsConflict> {

    OrganizationCopilotCodeReviewSettingsConflictTest() {
        super(
                OrganizationCopilotCodeReviewSettingsConflict.class,
                OrganizationCopilotCodeReviewSettingsConflict::of,
                OrganizationCopilotCodeReviewSettingsConflict::value,
                "unknown-value",
                OrganizationCopilotCodeReviewSettingsConflict.UNRECOGNIZED);
    }
}
