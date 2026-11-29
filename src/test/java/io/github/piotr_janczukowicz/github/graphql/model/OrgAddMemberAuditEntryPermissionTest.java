package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class OrgAddMemberAuditEntryPermissionTest extends AbstractOpenStringEnumTest<OrgAddMemberAuditEntryPermission> {

    OrgAddMemberAuditEntryPermissionTest() {
        super(
                OrgAddMemberAuditEntryPermission.class,
                OrgAddMemberAuditEntryPermission::of,
                OrgAddMemberAuditEntryPermission::value,
                "unknown-value",
                OrgAddMemberAuditEntryPermission.UNRECOGNIZED);
    }
}
