package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class CopilotCodeReviewRunnerConfiguredByTest extends AbstractOpenStringEnumTest<CopilotCodeReviewRunnerConfiguredBy> {

    CopilotCodeReviewRunnerConfiguredByTest() {
        super(
                CopilotCodeReviewRunnerConfiguredBy.class,
                CopilotCodeReviewRunnerConfiguredBy::of,
                CopilotCodeReviewRunnerConfiguredBy::value,
                "unknown-value",
                CopilotCodeReviewRunnerConfiguredBy.UNRECOGNIZED);
    }
}
