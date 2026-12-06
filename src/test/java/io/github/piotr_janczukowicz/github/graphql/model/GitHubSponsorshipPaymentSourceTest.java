package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSponsorshipPaymentSourceTest extends AbstractOpenStringEnumTest<GitHubSponsorshipPaymentSource> {

    GitHubSponsorshipPaymentSourceTest() {
        super(
                GitHubSponsorshipPaymentSource.class,
                GitHubSponsorshipPaymentSource::of,
                GitHubSponsorshipPaymentSource::value,
                "unknown-value",
                GitHubSponsorshipPaymentSource.UNRECOGNIZED);
    }
}
