package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class SponsorAndLifetimeValueOrderFieldTest extends AbstractClosedStringEnumTest<SponsorAndLifetimeValueOrderField> {

    SponsorAndLifetimeValueOrderFieldTest() {
        super(
                SponsorAndLifetimeValueOrderField.class,
                SponsorAndLifetimeValueOrderField::of,
                SponsorAndLifetimeValueOrderField::value,
                "unknown-value");
    }
}
