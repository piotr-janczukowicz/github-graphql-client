package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class PackageOrderFieldTest extends AbstractClosedStringEnumTest<PackageOrderField> {

    PackageOrderFieldTest() {
        super(PackageOrderField.class, PackageOrderField::of, PackageOrderField::value, "unknown-value");
    }
}
