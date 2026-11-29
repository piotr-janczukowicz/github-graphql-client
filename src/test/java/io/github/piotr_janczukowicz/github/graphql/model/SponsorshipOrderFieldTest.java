package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class SponsorshipOrderFieldTest extends AbstractClosedStringEnumTest<SponsorshipOrderField> {

    SponsorshipOrderFieldTest() {
        super(SponsorshipOrderField.class, SponsorshipOrderField::of, SponsorshipOrderField::value, "unknown-value");
    }
}
