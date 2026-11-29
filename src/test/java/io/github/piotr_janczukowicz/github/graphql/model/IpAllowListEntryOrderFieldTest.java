package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class IpAllowListEntryOrderFieldTest extends AbstractClosedStringEnumTest<IpAllowListEntryOrderField> {

    IpAllowListEntryOrderFieldTest() {
        super(
                IpAllowListEntryOrderField.class,
                IpAllowListEntryOrderField::of,
                IpAllowListEntryOrderField::value,
                "unknown-value");
    }
}
