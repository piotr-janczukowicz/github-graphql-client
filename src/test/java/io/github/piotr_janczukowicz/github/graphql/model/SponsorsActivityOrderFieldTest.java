package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class SponsorsActivityOrderFieldTest extends AbstractClosedStringEnumTest<SponsorsActivityOrderField> {

    SponsorsActivityOrderFieldTest() {
        super(
                SponsorsActivityOrderField.class,
                SponsorsActivityOrderField::of,
                SponsorsActivityOrderField::value,
                "unknown-value");
    }
}
