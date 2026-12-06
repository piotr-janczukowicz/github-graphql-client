package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepoChangeMergeSettingAuditEntryMergeTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepoChangeMergeSettingAuditEntryMergeType> {

    GitHubRepoChangeMergeSettingAuditEntryMergeTypeTest() {
        super(
                GitHubRepoChangeMergeSettingAuditEntryMergeType.class,
                GitHubRepoChangeMergeSettingAuditEntryMergeType::of,
                GitHubRepoChangeMergeSettingAuditEntryMergeType::value,
                "unknown-value",
                GitHubRepoChangeMergeSettingAuditEntryMergeType.UNRECOGNIZED);
    }
}
