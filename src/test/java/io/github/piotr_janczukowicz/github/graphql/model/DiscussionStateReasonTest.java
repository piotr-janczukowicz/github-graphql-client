package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class DiscussionStateReasonTest extends AbstractOpenStringEnumTest<DiscussionStateReason> {

    DiscussionStateReasonTest() {
        super(
                DiscussionStateReason.class,
                DiscussionStateReason::of,
                DiscussionStateReason::value,
                "unknown-value",
                DiscussionStateReason.UNRECOGNIZED);
    }
}
