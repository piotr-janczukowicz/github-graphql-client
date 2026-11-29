package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class SponsorOrderFieldTest extends AbstractClosedStringEnumTest<SponsorOrderField> {

    SponsorOrderFieldTest() {
        super(SponsorOrderField.class, SponsorOrderField::of, SponsorOrderField::value, "unknown-value");
    }
}
