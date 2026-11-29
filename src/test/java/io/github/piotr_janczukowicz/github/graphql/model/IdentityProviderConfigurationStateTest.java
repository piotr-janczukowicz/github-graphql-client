package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class IdentityProviderConfigurationStateTest extends AbstractClosedStringEnumTest<IdentityProviderConfigurationState> {

    IdentityProviderConfigurationStateTest() {
        super(
                IdentityProviderConfigurationState.class,
                IdentityProviderConfigurationState::of,
                IdentityProviderConfigurationState::value,
                "unknown-value");
    }
}
