package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class SponsorableOrderFieldTest extends AbstractClosedStringEnumTest<SponsorableOrderField> {

    SponsorableOrderFieldTest() {
        super(SponsorableOrderField.class, SponsorableOrderField::of, SponsorableOrderField::value, "unknown-value");
    }
}
