package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class SponsorshipNewsletterOrderFieldTest extends AbstractClosedStringEnumTest<SponsorshipNewsletterOrderField> {

    SponsorshipNewsletterOrderFieldTest() {
        super(
                SponsorshipNewsletterOrderField.class,
                SponsorshipNewsletterOrderField::of,
                SponsorshipNewsletterOrderField::value,
                "unknown-value");
    }
}
