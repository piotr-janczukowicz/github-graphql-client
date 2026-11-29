package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class OIDCProviderTypeTest extends AbstractOpenStringEnumTest<OIDCProviderType> {

    OIDCProviderTypeTest() {
        super(
                OIDCProviderType.class,
                OIDCProviderType::of,
                OIDCProviderType::value,
                "unknown-value",
                OIDCProviderType.UNRECOGNIZED);
    }
}
