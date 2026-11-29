package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class EnterpriseServerUserAccountsUploadSyncStateTest
        extends AbstractOpenStringEnumTest<EnterpriseServerUserAccountsUploadSyncState> {

    EnterpriseServerUserAccountsUploadSyncStateTest() {
        super(
                EnterpriseServerUserAccountsUploadSyncState.class,
                EnterpriseServerUserAccountsUploadSyncState::of,
                EnterpriseServerUserAccountsUploadSyncState::value,
                "unknown-value",
                EnterpriseServerUserAccountsUploadSyncState.UNRECOGNIZED);
    }
}
