package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class RepoCreateAuditEntryVisibilityTest extends AbstractOpenStringEnumTest<RepoCreateAuditEntryVisibility> {

    RepoCreateAuditEntryVisibilityTest() {
        super(
                RepoCreateAuditEntryVisibility.class,
                RepoCreateAuditEntryVisibility::of,
                RepoCreateAuditEntryVisibility::value,
                "unknown-value",
                RepoCreateAuditEntryVisibility.UNRECOGNIZED);
    }
}
