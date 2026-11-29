package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class RepoAddMemberAuditEntryVisibilityTest extends AbstractOpenStringEnumTest<RepoAddMemberAuditEntryVisibility> {

    RepoAddMemberAuditEntryVisibilityTest() {
        super(
                RepoAddMemberAuditEntryVisibility.class,
                RepoAddMemberAuditEntryVisibility::of,
                RepoAddMemberAuditEntryVisibility::value,
                "unknown-value",
                RepoAddMemberAuditEntryVisibility.UNRECOGNIZED);
    }
}
