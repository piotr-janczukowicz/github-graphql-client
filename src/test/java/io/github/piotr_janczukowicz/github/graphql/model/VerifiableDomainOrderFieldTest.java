package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class VerifiableDomainOrderFieldTest extends AbstractClosedStringEnumTest<VerifiableDomainOrderField> {

    VerifiableDomainOrderFieldTest() {
        super(
                VerifiableDomainOrderField.class,
                VerifiableDomainOrderField::of,
                VerifiableDomainOrderField::value,
                "unknown-value");
    }
}
