package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepoArchivedAuditEntryVisibilityTest
        extends AbstractOpenStringEnumTest<GitHubRepoArchivedAuditEntryVisibility> {

    GitHubRepoArchivedAuditEntryVisibilityTest() {
        super(
                GitHubRepoArchivedAuditEntryVisibility.class,
                GitHubRepoArchivedAuditEntryVisibility::of,
                GitHubRepoArchivedAuditEntryVisibility::value,
                "unknown-value",
                GitHubRepoArchivedAuditEntryVisibility.UNRECOGNIZED);
    }
}
