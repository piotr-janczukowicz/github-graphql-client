package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class EnterpriseOrderFieldTest extends AbstractClosedStringEnumTest<EnterpriseOrderField> {

    EnterpriseOrderFieldTest() {
        super(EnterpriseOrderField.class, EnterpriseOrderField::of, EnterpriseOrderField::value, "unknown-value");
    }
}
