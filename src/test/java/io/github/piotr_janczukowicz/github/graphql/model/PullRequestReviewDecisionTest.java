package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class PullRequestReviewDecisionTest extends AbstractOpenStringEnumTest<PullRequestReviewDecision> {

    PullRequestReviewDecisionTest() {
        super(
                PullRequestReviewDecision.class,
                PullRequestReviewDecision::of,
                PullRequestReviewDecision::value,
                "unknown-value",
                PullRequestReviewDecision.UNRECOGNIZED);
    }
}
