package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class OrgRemoveOutsideCollaboratorAuditEntryReasonTest
        extends AbstractOpenStringEnumTest<OrgRemoveOutsideCollaboratorAuditEntryReason> {

    OrgRemoveOutsideCollaboratorAuditEntryReasonTest() {
        super(
                OrgRemoveOutsideCollaboratorAuditEntryReason.class,
                OrgRemoveOutsideCollaboratorAuditEntryReason::of,
                OrgRemoveOutsideCollaboratorAuditEntryReason::value,
                "unknown-value",
                OrgRemoveOutsideCollaboratorAuditEntryReason.UNRECOGNIZED);
    }
}
