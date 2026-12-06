package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOauthApplicationCreateAuditEntryStateTest
        extends AbstractOpenStringEnumTest<GitHubOauthApplicationCreateAuditEntryState> {

    GitHubOauthApplicationCreateAuditEntryStateTest() {
        super(
                GitHubOauthApplicationCreateAuditEntryState.class,
                GitHubOauthApplicationCreateAuditEntryState::of,
                GitHubOauthApplicationCreateAuditEntryState::value,
                "unknown-value",
                GitHubOauthApplicationCreateAuditEntryState.UNRECOGNIZED);
    }
}
