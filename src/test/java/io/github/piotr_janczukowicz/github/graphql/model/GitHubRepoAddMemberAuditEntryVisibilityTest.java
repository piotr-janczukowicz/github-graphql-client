package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepoAddMemberAuditEntryVisibilityTest
        extends AbstractOpenStringEnumTest<GitHubRepoAddMemberAuditEntryVisibility> {

    GitHubRepoAddMemberAuditEntryVisibilityTest() {
        super(
                GitHubRepoAddMemberAuditEntryVisibility.class,
                GitHubRepoAddMemberAuditEntryVisibility::of,
                GitHubRepoAddMemberAuditEntryVisibility::value,
                "unknown-value",
                GitHubRepoAddMemberAuditEntryVisibility.UNRECOGNIZED);
    }
}
