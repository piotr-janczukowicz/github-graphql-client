package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class CopilotCodeReviewEffortLevelTest extends AbstractOpenStringEnumTest<CopilotCodeReviewEffortLevel> {

    CopilotCodeReviewEffortLevelTest() {
        super(
                CopilotCodeReviewEffortLevel.class,
                CopilotCodeReviewEffortLevel::of,
                CopilotCodeReviewEffortLevel::value,
                "unknown-value",
                CopilotCodeReviewEffortLevel.UNRECOGNIZED);
    }
}
