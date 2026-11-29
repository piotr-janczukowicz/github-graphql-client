package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class LabelOrderFieldTest extends AbstractClosedStringEnumTest<LabelOrderField> {

    LabelOrderFieldTest() {
        super(LabelOrderField.class, LabelOrderField::of, LabelOrderField::value, "unknown-value");
    }
}
