package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class RepoChangeMergeSettingAuditEntryMergeTypeTest
        extends AbstractOpenStringEnumTest<RepoChangeMergeSettingAuditEntryMergeType> {

    RepoChangeMergeSettingAuditEntryMergeTypeTest() {
        super(
                RepoChangeMergeSettingAuditEntryMergeType.class,
                RepoChangeMergeSettingAuditEntryMergeType::of,
                RepoChangeMergeSettingAuditEntryMergeType::value,
                "unknown-value",
                RepoChangeMergeSettingAuditEntryMergeType.UNRECOGNIZED);
    }
}
