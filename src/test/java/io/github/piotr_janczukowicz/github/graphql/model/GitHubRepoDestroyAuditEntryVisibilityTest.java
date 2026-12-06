package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepoDestroyAuditEntryVisibilityTest
        extends AbstractOpenStringEnumTest<GitHubRepoDestroyAuditEntryVisibility> {

    GitHubRepoDestroyAuditEntryVisibilityTest() {
        super(
                GitHubRepoDestroyAuditEntryVisibility.class,
                GitHubRepoDestroyAuditEntryVisibility::of,
                GitHubRepoDestroyAuditEntryVisibility::value,
                "unknown-value",
                GitHubRepoDestroyAuditEntryVisibility.UNRECOGNIZED);
    }
}
