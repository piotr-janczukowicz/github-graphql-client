package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class EnvironmentOrderFieldTest extends AbstractClosedStringEnumTest<EnvironmentOrderField> {

    EnvironmentOrderFieldTest() {
        super(EnvironmentOrderField.class, EnvironmentOrderField::of, EnvironmentOrderField::value, "unknown-value");
    }
}
