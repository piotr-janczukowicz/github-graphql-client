package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class CopilotCodeReviewSourceKindTest extends AbstractOpenStringEnumTest<CopilotCodeReviewSourceKind> {

    CopilotCodeReviewSourceKindTest() {
        super(
                CopilotCodeReviewSourceKind.class,
                CopilotCodeReviewSourceKind::of,
                CopilotCodeReviewSourceKind::value,
                "unknown-value",
                CopilotCodeReviewSourceKind.UNRECOGNIZED);
    }
}
