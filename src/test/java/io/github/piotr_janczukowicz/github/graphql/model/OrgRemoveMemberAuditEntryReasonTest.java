package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class OrgRemoveMemberAuditEntryReasonTest extends AbstractOpenStringEnumTest<OrgRemoveMemberAuditEntryReason> {

    OrgRemoveMemberAuditEntryReasonTest() {
        super(
                OrgRemoveMemberAuditEntryReason.class,
                OrgRemoveMemberAuditEntryReason::of,
                OrgRemoveMemberAuditEntryReason::value,
                "unknown-value",
                OrgRemoveMemberAuditEntryReason.UNRECOGNIZED);
    }
}
