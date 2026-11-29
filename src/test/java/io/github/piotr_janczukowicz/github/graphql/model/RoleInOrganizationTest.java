package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class RoleInOrganizationTest extends AbstractClosedStringEnumTest<RoleInOrganization> {

    RoleInOrganizationTest() {
        super(RoleInOrganization.class, RoleInOrganization::of, RoleInOrganization::value, "unknown-value");
    }
}
