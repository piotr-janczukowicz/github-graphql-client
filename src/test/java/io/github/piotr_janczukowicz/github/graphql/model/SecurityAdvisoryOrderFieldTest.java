package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class SecurityAdvisoryOrderFieldTest extends AbstractClosedStringEnumTest<SecurityAdvisoryOrderField> {

    SecurityAdvisoryOrderFieldTest() {
        super(
                SecurityAdvisoryOrderField.class,
                SecurityAdvisoryOrderField::of,
                SecurityAdvisoryOrderField::value,
                "unknown-value");
    }
}
