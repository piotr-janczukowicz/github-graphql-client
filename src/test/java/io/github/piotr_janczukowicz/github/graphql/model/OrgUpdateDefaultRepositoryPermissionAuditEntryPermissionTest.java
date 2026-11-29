package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class OrgUpdateDefaultRepositoryPermissionAuditEntryPermissionTest
        extends AbstractOpenStringEnumTest<OrgUpdateDefaultRepositoryPermissionAuditEntryPermission> {

    OrgUpdateDefaultRepositoryPermissionAuditEntryPermissionTest() {
        super(
                OrgUpdateDefaultRepositoryPermissionAuditEntryPermission.class,
                OrgUpdateDefaultRepositoryPermissionAuditEntryPermission::of,
                OrgUpdateDefaultRepositoryPermissionAuditEntryPermission::value,
                "unknown-value",
                OrgUpdateDefaultRepositoryPermissionAuditEntryPermission.UNRECOGNIZED);
    }
}
