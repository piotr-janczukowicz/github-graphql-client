package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class OrgRemoveMemberAuditEntryMembershipTypeTest
        extends AbstractOpenStringEnumTest<OrgRemoveMemberAuditEntryMembershipType> {

    OrgRemoveMemberAuditEntryMembershipTypeTest() {
        super(
                OrgRemoveMemberAuditEntryMembershipType.class,
                OrgRemoveMemberAuditEntryMembershipType::of,
                OrgRemoveMemberAuditEntryMembershipType::value,
                "unknown-value",
                OrgRemoveMemberAuditEntryMembershipType.UNRECOGNIZED);
    }
}
