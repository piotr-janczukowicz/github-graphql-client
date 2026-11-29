package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class ThreadSubscriptionFormActionTest extends AbstractOpenStringEnumTest<ThreadSubscriptionFormAction> {

    ThreadSubscriptionFormActionTest() {
        super(
                ThreadSubscriptionFormAction.class,
                ThreadSubscriptionFormAction::of,
                ThreadSubscriptionFormAction::value,
                "unknown-value",
                ThreadSubscriptionFormAction.UNRECOGNIZED);
    }
}
