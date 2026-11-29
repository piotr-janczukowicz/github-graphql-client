package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class OrganizationOrderFieldTest extends AbstractClosedStringEnumTest<OrganizationOrderField> {

    OrganizationOrderFieldTest() {
        super(OrganizationOrderField.class, OrganizationOrderField::of, OrganizationOrderField::value, "unknown-value");
    }
}
