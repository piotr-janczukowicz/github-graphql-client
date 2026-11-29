package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class UserBlockDurationTest extends AbstractOpenStringEnumTest<UserBlockDuration> {

    UserBlockDurationTest() {
        super(
                UserBlockDuration.class,
                UserBlockDuration::of,
                UserBlockDuration::value,
                "unknown-value",
                UserBlockDuration.UNRECOGNIZED);
    }
}
