package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrgUpdateMemberAuditEntryPermissionTest
        extends AbstractOpenStringEnumTest<GitHubOrgUpdateMemberAuditEntryPermission> {

    GitHubOrgUpdateMemberAuditEntryPermissionTest() {
        super(
                GitHubOrgUpdateMemberAuditEntryPermission.class,
                GitHubOrgUpdateMemberAuditEntryPermission::of,
                GitHubOrgUpdateMemberAuditEntryPermission::value,
                "unknown-value",
                GitHubOrgUpdateMemberAuditEntryPermission.UNRECOGNIZED);
    }
}
