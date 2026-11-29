package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class RepoDestroyAuditEntryVisibilityTest extends AbstractOpenStringEnumTest<RepoDestroyAuditEntryVisibility> {

    RepoDestroyAuditEntryVisibilityTest() {
        super(
                RepoDestroyAuditEntryVisibility.class,
                RepoDestroyAuditEntryVisibility::of,
                RepoDestroyAuditEntryVisibility::value,
                "unknown-value",
                RepoDestroyAuditEntryVisibility.UNRECOGNIZED);
    }
}
