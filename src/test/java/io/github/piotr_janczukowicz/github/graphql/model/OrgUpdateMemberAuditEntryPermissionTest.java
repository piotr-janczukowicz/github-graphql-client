package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class OrgUpdateMemberAuditEntryPermissionTest extends AbstractOpenStringEnumTest<OrgUpdateMemberAuditEntryPermission> {

    OrgUpdateMemberAuditEntryPermissionTest() {
        super(
                OrgUpdateMemberAuditEntryPermission.class,
                OrgUpdateMemberAuditEntryPermission::of,
                OrgUpdateMemberAuditEntryPermission::value,
                "unknown-value",
                OrgUpdateMemberAuditEntryPermission.UNRECOGNIZED);
    }
}
