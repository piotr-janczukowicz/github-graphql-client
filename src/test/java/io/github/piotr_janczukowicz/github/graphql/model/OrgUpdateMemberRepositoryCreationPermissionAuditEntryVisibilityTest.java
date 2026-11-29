package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class OrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibilityTest
        extends AbstractOpenStringEnumTest<OrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility> {

    OrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibilityTest() {
        super(
                OrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility.class,
                OrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility::of,
                OrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility::value,
                "unknown-value",
                OrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility.UNRECOGNIZED);
    }
}
