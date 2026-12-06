package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrgRemoveMemberAuditEntryMembershipTypeTest
        extends AbstractOpenStringEnumTest<GitHubOrgRemoveMemberAuditEntryMembershipType> {

    GitHubOrgRemoveMemberAuditEntryMembershipTypeTest() {
        super(
                GitHubOrgRemoveMemberAuditEntryMembershipType.class,
                GitHubOrgRemoveMemberAuditEntryMembershipType::of,
                GitHubOrgRemoveMemberAuditEntryMembershipType::value,
                "unknown-value",
                GitHubOrgRemoveMemberAuditEntryMembershipType.UNRECOGNIZED);
    }
}
