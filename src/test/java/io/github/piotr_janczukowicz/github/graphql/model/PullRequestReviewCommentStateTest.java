package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class PullRequestReviewCommentStateTest extends AbstractOpenStringEnumTest<PullRequestReviewCommentState> {

    PullRequestReviewCommentStateTest() {
        super(
                PullRequestReviewCommentState.class,
                PullRequestReviewCommentState::of,
                PullRequestReviewCommentState::value,
                "unknown-value",
                PullRequestReviewCommentState.UNRECOGNIZED);
    }
}
