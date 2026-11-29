package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class RefOrderFieldTest extends AbstractClosedStringEnumTest<RefOrderField> {

    RefOrderFieldTest() {
        super(RefOrderField.class, RefOrderField::of, RefOrderField::value, "unknown-value");
    }
}
