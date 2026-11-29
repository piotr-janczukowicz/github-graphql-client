package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class IssueDependencyOrderFieldTest extends AbstractClosedStringEnumTest<IssueDependencyOrderField> {

    IssueDependencyOrderFieldTest() {
        super(
                IssueDependencyOrderField.class,
                IssueDependencyOrderField::of,
                IssueDependencyOrderField::value,
                "unknown-value");
    }
}
