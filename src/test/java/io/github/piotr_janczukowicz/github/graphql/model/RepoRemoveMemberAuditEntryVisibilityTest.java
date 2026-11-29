package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class RepoRemoveMemberAuditEntryVisibilityTest
        extends AbstractOpenStringEnumTest<RepoRemoveMemberAuditEntryVisibility> {

    RepoRemoveMemberAuditEntryVisibilityTest() {
        super(
                RepoRemoveMemberAuditEntryVisibility.class,
                RepoRemoveMemberAuditEntryVisibility::of,
                RepoRemoveMemberAuditEntryVisibility::value,
                "unknown-value",
                RepoRemoveMemberAuditEntryVisibility.UNRECOGNIZED);
    }
}
