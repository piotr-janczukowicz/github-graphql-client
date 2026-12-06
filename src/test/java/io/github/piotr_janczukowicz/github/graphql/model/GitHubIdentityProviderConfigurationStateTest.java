package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubIdentityProviderConfigurationStateTest
        extends AbstractClosedStringEnumTest<GitHubIdentityProviderConfigurationState> {

    GitHubIdentityProviderConfigurationStateTest() {
        super(
                GitHubIdentityProviderConfigurationState.class,
                GitHubIdentityProviderConfigurationState::of,
                GitHubIdentityProviderConfigurationState::value,
                "unknown-value");
    }
}
