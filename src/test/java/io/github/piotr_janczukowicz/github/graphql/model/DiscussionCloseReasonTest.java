package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class DiscussionCloseReasonTest extends AbstractClosedStringEnumTest<DiscussionCloseReason> {

    DiscussionCloseReasonTest() {
        super(DiscussionCloseReason.class, DiscussionCloseReason::of, DiscussionCloseReason::value, "unknown-value");
    }
}
