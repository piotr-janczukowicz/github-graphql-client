package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class EnterpriseUserAccountMembershipRoleTest
        extends AbstractClosedStringEnumTest<EnterpriseUserAccountMembershipRole> {

    EnterpriseUserAccountMembershipRoleTest() {
        super(
                EnterpriseUserAccountMembershipRole.class,
                EnterpriseUserAccountMembershipRole::of,
                EnterpriseUserAccountMembershipRole::value,
                "unknown-value");
    }
}
