package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class OrganizationInvitationRoleTest extends AbstractOpenStringEnumTest<OrganizationInvitationRole> {

    OrganizationInvitationRoleTest() {
        super(
                OrganizationInvitationRole.class,
                OrganizationInvitationRole::of,
                OrganizationInvitationRole::value,
                "unknown-value",
                OrganizationInvitationRole.UNRECOGNIZED);
    }
}
