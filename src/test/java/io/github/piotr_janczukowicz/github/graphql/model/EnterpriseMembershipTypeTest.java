package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class EnterpriseMembershipTypeTest extends AbstractClosedStringEnumTest<EnterpriseMembershipType> {

    EnterpriseMembershipTypeTest() {
        super(
                EnterpriseMembershipType.class,
                EnterpriseMembershipType::of,
                EnterpriseMembershipType::value,
                "unknown-value");
    }
}
