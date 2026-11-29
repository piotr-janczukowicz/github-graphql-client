package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class DiscussionStateTest extends AbstractClosedStringEnumTest<DiscussionState> {

    DiscussionStateTest() {
        super(DiscussionState.class, DiscussionState::of, DiscussionState::value, "unknown-value");
    }
}
