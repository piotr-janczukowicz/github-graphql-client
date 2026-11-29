package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class OrganizationInvitationTypeTest extends AbstractOpenStringEnumTest<OrganizationInvitationType> {

    OrganizationInvitationTypeTest() {
        super(
                OrganizationInvitationType.class,
                OrganizationInvitationType::of,
                OrganizationInvitationType::value,
                "unknown-value",
                OrganizationInvitationType.UNRECOGNIZED);
    }
}
