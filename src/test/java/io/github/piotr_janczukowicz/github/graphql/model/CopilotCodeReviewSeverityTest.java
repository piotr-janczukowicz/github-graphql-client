package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class CopilotCodeReviewSeverityTest extends AbstractOpenStringEnumTest<CopilotCodeReviewSeverity> {

    CopilotCodeReviewSeverityTest() {
        super(
                CopilotCodeReviewSeverity.class,
                CopilotCodeReviewSeverity::of,
                CopilotCodeReviewSeverity::value,
                "unknown-value",
                CopilotCodeReviewSeverity.UNRECOGNIZED);
    }
}
