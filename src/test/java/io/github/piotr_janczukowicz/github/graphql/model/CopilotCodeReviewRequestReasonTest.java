package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class CopilotCodeReviewRequestReasonTest extends AbstractOpenStringEnumTest<CopilotCodeReviewRequestReason> {

    CopilotCodeReviewRequestReasonTest() {
        super(
                CopilotCodeReviewRequestReason.class,
                CopilotCodeReviewRequestReason::of,
                CopilotCodeReviewRequestReason::value,
                "unknown-value",
                CopilotCodeReviewRequestReason.UNRECOGNIZED);
    }
}
