package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class RepoAccessAuditEntryVisibilityTest extends AbstractOpenStringEnumTest<RepoAccessAuditEntryVisibility> {

    RepoAccessAuditEntryVisibilityTest() {
        super(
                RepoAccessAuditEntryVisibility.class,
                RepoAccessAuditEntryVisibility::of,
                RepoAccessAuditEntryVisibility::value,
                "unknown-value",
                RepoAccessAuditEntryVisibility.UNRECOGNIZED);
    }
}
