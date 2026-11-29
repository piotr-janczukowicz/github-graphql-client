package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class SponsorsActivityPeriodTest extends AbstractClosedStringEnumTest<SponsorsActivityPeriod> {

    SponsorsActivityPeriodTest() {
        super(SponsorsActivityPeriod.class, SponsorsActivityPeriod::of, SponsorsActivityPeriod::value, "unknown-value");
    }
}
