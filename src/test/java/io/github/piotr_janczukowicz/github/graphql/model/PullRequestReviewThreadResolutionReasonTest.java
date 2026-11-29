package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class PullRequestReviewThreadResolutionReasonTest
        extends AbstractClosedStringEnumTest<PullRequestReviewThreadResolutionReason> {

    PullRequestReviewThreadResolutionReasonTest() {
        super(
                PullRequestReviewThreadResolutionReason.class,
                PullRequestReviewThreadResolutionReason::of,
                PullRequestReviewThreadResolutionReason::value,
                "unknown-value");
    }
}
