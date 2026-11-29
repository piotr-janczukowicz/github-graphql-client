package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class SecurityAdvisoryIdentifierTypeTest extends AbstractClosedStringEnumTest<SecurityAdvisoryIdentifierType> {

    SecurityAdvisoryIdentifierTypeTest() {
        super(
                SecurityAdvisoryIdentifierType.class,
                SecurityAdvisoryIdentifierType::of,
                SecurityAdvisoryIdentifierType::value,
                "unknown-value");
    }
}
