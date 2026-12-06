package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrgRemoveMemberAuditEntryReasonTest
        extends AbstractOpenStringEnumTest<GitHubOrgRemoveMemberAuditEntryReason> {

    GitHubOrgRemoveMemberAuditEntryReasonTest() {
        super(
                GitHubOrgRemoveMemberAuditEntryReason.class,
                GitHubOrgRemoveMemberAuditEntryReason::of,
                GitHubOrgRemoveMemberAuditEntryReason::value,
                "unknown-value",
                GitHubOrgRemoveMemberAuditEntryReason.UNRECOGNIZED);
    }
}
