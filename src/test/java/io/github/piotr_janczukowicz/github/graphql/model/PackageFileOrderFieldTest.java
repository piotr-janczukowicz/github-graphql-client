package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class PackageFileOrderFieldTest extends AbstractClosedStringEnumTest<PackageFileOrderField> {

    PackageFileOrderFieldTest() {
        super(PackageFileOrderField.class, PackageFileOrderField::of, PackageFileOrderField::value, "unknown-value");
    }
}
