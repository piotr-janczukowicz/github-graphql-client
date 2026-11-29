package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class RepoArchivedAuditEntryVisibilityTest extends AbstractOpenStringEnumTest<RepoArchivedAuditEntryVisibility> {

    RepoArchivedAuditEntryVisibilityTest() {
        super(
                RepoArchivedAuditEntryVisibility.class,
                RepoArchivedAuditEntryVisibility::of,
                RepoArchivedAuditEntryVisibility::value,
                "unknown-value",
                RepoArchivedAuditEntryVisibility.UNRECOGNIZED);
    }
}
