package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepoCreateAuditEntryVisibilityTest
        extends AbstractOpenStringEnumTest<GitHubRepoCreateAuditEntryVisibility> {

    GitHubRepoCreateAuditEntryVisibilityTest() {
        super(
                GitHubRepoCreateAuditEntryVisibility.class,
                GitHubRepoCreateAuditEntryVisibility::of,
                GitHubRepoCreateAuditEntryVisibility::value,
                "unknown-value",
                GitHubRepoCreateAuditEntryVisibility.UNRECOGNIZED);
    }
}
