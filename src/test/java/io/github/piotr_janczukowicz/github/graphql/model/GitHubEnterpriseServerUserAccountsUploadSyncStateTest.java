package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnterpriseServerUserAccountsUploadSyncStateTest
        extends AbstractOpenStringEnumTest<GitHubEnterpriseServerUserAccountsUploadSyncState> {

    GitHubEnterpriseServerUserAccountsUploadSyncStateTest() {
        super(
                GitHubEnterpriseServerUserAccountsUploadSyncState.class,
                GitHubEnterpriseServerUserAccountsUploadSyncState::of,
                GitHubEnterpriseServerUserAccountsUploadSyncState::value,
                "unknown-value",
                GitHubEnterpriseServerUserAccountsUploadSyncState.UNRECOGNIZED);
    }
}
