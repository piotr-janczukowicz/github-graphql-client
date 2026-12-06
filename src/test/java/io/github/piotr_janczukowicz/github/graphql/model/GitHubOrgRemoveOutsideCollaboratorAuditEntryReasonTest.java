package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrgRemoveOutsideCollaboratorAuditEntryReasonTest
        extends AbstractOpenStringEnumTest<GitHubOrgRemoveOutsideCollaboratorAuditEntryReason> {

    GitHubOrgRemoveOutsideCollaboratorAuditEntryReasonTest() {
        super(
                GitHubOrgRemoveOutsideCollaboratorAuditEntryReason.class,
                GitHubOrgRemoveOutsideCollaboratorAuditEntryReason::of,
                GitHubOrgRemoveOutsideCollaboratorAuditEntryReason::value,
                "unknown-value",
                GitHubOrgRemoveOutsideCollaboratorAuditEntryReason.UNRECOGNIZED);
    }
}
