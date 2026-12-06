package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepoRemoveMemberAuditEntryVisibilityTest
        extends AbstractOpenStringEnumTest<GitHubRepoRemoveMemberAuditEntryVisibility> {

    GitHubRepoRemoveMemberAuditEntryVisibilityTest() {
        super(
                GitHubRepoRemoveMemberAuditEntryVisibility.class,
                GitHubRepoRemoveMemberAuditEntryVisibility::of,
                GitHubRepoRemoveMemberAuditEntryVisibility::value,
                "unknown-value",
                GitHubRepoRemoveMemberAuditEntryVisibility.UNRECOGNIZED);
    }
}
