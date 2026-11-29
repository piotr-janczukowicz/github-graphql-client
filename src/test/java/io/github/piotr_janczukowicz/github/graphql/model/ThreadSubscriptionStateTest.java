package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class ThreadSubscriptionStateTest extends AbstractOpenStringEnumTest<ThreadSubscriptionState> {

    ThreadSubscriptionStateTest() {
        super(
                ThreadSubscriptionState.class,
                ThreadSubscriptionState::of,
                ThreadSubscriptionState::value,
                "unknown-value",
                ThreadSubscriptionState.UNRECOGNIZED);
    }
}
