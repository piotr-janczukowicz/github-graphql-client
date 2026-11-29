package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class PullRequestReviewEventTest extends AbstractClosedStringEnumTest<PullRequestReviewEvent> {

    PullRequestReviewEventTest() {
        super(PullRequestReviewEvent.class, PullRequestReviewEvent::of, PullRequestReviewEvent::value, "unknown-value");
    }
}
