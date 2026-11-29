package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class RepositoryOrderFieldTest extends AbstractClosedStringEnumTest<RepositoryOrderField> {

    RepositoryOrderFieldTest() {
        super(RepositoryOrderField.class, RepositoryOrderField::of, RepositoryOrderField::value, "unknown-value");
    }
}
