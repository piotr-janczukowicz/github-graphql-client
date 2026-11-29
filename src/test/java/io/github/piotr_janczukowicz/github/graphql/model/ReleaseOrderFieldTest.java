package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class ReleaseOrderFieldTest extends AbstractClosedStringEnumTest<ReleaseOrderField> {

    ReleaseOrderFieldTest() {
        super(ReleaseOrderField.class, ReleaseOrderField::of, ReleaseOrderField::value, "unknown-value");
    }
}
