package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class SponsorsTierOrderFieldTest extends AbstractClosedStringEnumTest<SponsorsTierOrderField> {

    SponsorsTierOrderFieldTest() {
        super(SponsorsTierOrderField.class, SponsorsTierOrderField::of, SponsorsTierOrderField::value, "unknown-value");
    }
}
