package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class StatusStateTest extends AbstractOpenStringEnumTest<StatusState> {

    StatusStateTest() {
        super(StatusState.class, StatusState::of, StatusState::value, "unknown-value", StatusState.UNRECOGNIZED);
    }
}
