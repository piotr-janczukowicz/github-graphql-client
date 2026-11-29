package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class SponsorsCountryOrRegionCodeTest extends AbstractClosedStringEnumTest<SponsorsCountryOrRegionCode> {

    SponsorsCountryOrRegionCodeTest() {
        super(
                SponsorsCountryOrRegionCode.class,
                SponsorsCountryOrRegionCode::of,
                SponsorsCountryOrRegionCode::value,
                "unknown-value");
    }
}
