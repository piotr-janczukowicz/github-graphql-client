package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrgRemoveOutsideCollaboratorAuditEntryMembershipTypeTest
        extends AbstractOpenStringEnumTest<GitHubOrgRemoveOutsideCollaboratorAuditEntryMembershipType> {

    GitHubOrgRemoveOutsideCollaboratorAuditEntryMembershipTypeTest() {
        super(
                GitHubOrgRemoveOutsideCollaboratorAuditEntryMembershipType.class,
                GitHubOrgRemoveOutsideCollaboratorAuditEntryMembershipType::of,
                GitHubOrgRemoveOutsideCollaboratorAuditEntryMembershipType::value,
                "unknown-value",
                GitHubOrgRemoveOutsideCollaboratorAuditEntryMembershipType.UNRECOGNIZED);
    }
}
