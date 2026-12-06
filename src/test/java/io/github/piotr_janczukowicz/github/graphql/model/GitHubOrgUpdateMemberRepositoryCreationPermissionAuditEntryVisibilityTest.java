package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibilityTest
        extends AbstractOpenStringEnumTest<GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility> {

    GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibilityTest() {
        super(
                GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility.class,
                GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility::of,
                GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility::value,
                "unknown-value",
                GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility.UNRECOGNIZED);
    }
}
