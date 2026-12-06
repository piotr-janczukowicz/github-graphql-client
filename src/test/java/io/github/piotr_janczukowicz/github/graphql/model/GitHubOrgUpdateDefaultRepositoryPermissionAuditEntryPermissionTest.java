package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrgUpdateDefaultRepositoryPermissionAuditEntryPermissionTest
        extends AbstractOpenStringEnumTest<GitHubOrgUpdateDefaultRepositoryPermissionAuditEntryPermission> {

    GitHubOrgUpdateDefaultRepositoryPermissionAuditEntryPermissionTest() {
        super(
                GitHubOrgUpdateDefaultRepositoryPermissionAuditEntryPermission.class,
                GitHubOrgUpdateDefaultRepositoryPermissionAuditEntryPermission::of,
                GitHubOrgUpdateDefaultRepositoryPermissionAuditEntryPermission::value,
                "unknown-value",
                GitHubOrgUpdateDefaultRepositoryPermissionAuditEntryPermission.UNRECOGNIZED);
    }
}
