package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrgAddMemberAuditEntryPermissionTest
        extends AbstractOpenStringEnumTest<GitHubOrgAddMemberAuditEntryPermission> {

    GitHubOrgAddMemberAuditEntryPermissionTest() {
        super(
                GitHubOrgAddMemberAuditEntryPermission.class,
                GitHubOrgAddMemberAuditEntryPermission::of,
                GitHubOrgAddMemberAuditEntryPermission::value,
                "unknown-value",
                GitHubOrgAddMemberAuditEntryPermission.UNRECOGNIZED);
    }
}
