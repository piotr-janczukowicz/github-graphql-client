package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class SponsorshipPaymentSourceTest extends AbstractOpenStringEnumTest<SponsorshipPaymentSource> {

    SponsorshipPaymentSourceTest() {
        super(
                SponsorshipPaymentSource.class,
                SponsorshipPaymentSource::of,
                SponsorshipPaymentSource::value,
                "unknown-value",
                SponsorshipPaymentSource.UNRECOGNIZED);
    }
}
