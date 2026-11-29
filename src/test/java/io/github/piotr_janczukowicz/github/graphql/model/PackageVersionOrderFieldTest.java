package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class PackageVersionOrderFieldTest extends AbstractClosedStringEnumTest<PackageVersionOrderField> {

    PackageVersionOrderFieldTest() {
        super(
                PackageVersionOrderField.class,
                PackageVersionOrderField::of,
                PackageVersionOrderField::value,
                "unknown-value");
    }
}
