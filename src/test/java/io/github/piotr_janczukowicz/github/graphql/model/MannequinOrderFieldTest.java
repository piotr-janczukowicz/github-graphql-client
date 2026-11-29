package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class MannequinOrderFieldTest extends AbstractClosedStringEnumTest<MannequinOrderField> {

    MannequinOrderFieldTest() {
        super(MannequinOrderField.class, MannequinOrderField::of, MannequinOrderField::value, "unknown-value");
    }
}
