package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class TwoFactorCredentialSecurityTypeTest extends AbstractClosedStringEnumTest<TwoFactorCredentialSecurityType> {

    TwoFactorCredentialSecurityTypeTest() {
        super(
                TwoFactorCredentialSecurityType.class,
                TwoFactorCredentialSecurityType::of,
                TwoFactorCredentialSecurityType::value,
                "unknown-value");
    }
}
