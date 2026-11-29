package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class OauthApplicationCreateAuditEntryStateTest
        extends AbstractOpenStringEnumTest<OauthApplicationCreateAuditEntryState> {

    OauthApplicationCreateAuditEntryStateTest() {
        super(
                OauthApplicationCreateAuditEntryState.class,
                OauthApplicationCreateAuditEntryState::of,
                OauthApplicationCreateAuditEntryState::value,
                "unknown-value",
                OauthApplicationCreateAuditEntryState.UNRECOGNIZED);
    }
}
