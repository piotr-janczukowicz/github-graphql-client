package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepoAccessAuditEntryVisibilityTest
        extends AbstractOpenStringEnumTest<GitHubRepoAccessAuditEntryVisibility> {

    GitHubRepoAccessAuditEntryVisibilityTest() {
        super(
                GitHubRepoAccessAuditEntryVisibility.class,
                GitHubRepoAccessAuditEntryVisibility::of,
                GitHubRepoAccessAuditEntryVisibility::value,
                "unknown-value",
                GitHubRepoAccessAuditEntryVisibility.UNRECOGNIZED);
    }
}
