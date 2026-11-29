package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class OrgRemoveOutsideCollaboratorAuditEntryMembershipTypeTest
        extends AbstractOpenStringEnumTest<OrgRemoveOutsideCollaboratorAuditEntryMembershipType> {

    OrgRemoveOutsideCollaboratorAuditEntryMembershipTypeTest() {
        super(
                OrgRemoveOutsideCollaboratorAuditEntryMembershipType.class,
                OrgRemoveOutsideCollaboratorAuditEntryMembershipType::of,
                OrgRemoveOutsideCollaboratorAuditEntryMembershipType::value,
                "unknown-value",
                OrgRemoveOutsideCollaboratorAuditEntryMembershipType.UNRECOGNIZED);
    }
}
