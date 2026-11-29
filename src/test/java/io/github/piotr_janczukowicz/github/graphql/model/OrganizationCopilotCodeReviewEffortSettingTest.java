package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class OrganizationCopilotCodeReviewEffortSettingTest
        extends AbstractClosedStringEnumTest<OrganizationCopilotCodeReviewEffortSetting> {

    OrganizationCopilotCodeReviewEffortSettingTest() {
        super(
                OrganizationCopilotCodeReviewEffortSetting.class,
                OrganizationCopilotCodeReviewEffortSetting::of,
                OrganizationCopilotCodeReviewEffortSetting::value,
                "unknown-value");
    }
}
