package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class RequestableCheckStatusStateTest extends AbstractClosedStringEnumTest<RequestableCheckStatusState> {

    RequestableCheckStatusStateTest() {
        super(
                RequestableCheckStatusState.class,
                RequestableCheckStatusState::of,
                RequestableCheckStatusState::value,
                "unknown-value");
    }
}
