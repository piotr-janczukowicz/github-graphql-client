package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSponsorsCountryOrRegionCodeTest extends AbstractClosedStringEnumTest<GitHubSponsorsCountryOrRegionCode> {

    GitHubSponsorsCountryOrRegionCodeTest() {
        super(
                GitHubSponsorsCountryOrRegionCode.class,
                GitHubSponsorsCountryOrRegionCode::of,
                GitHubSponsorsCountryOrRegionCode::value,
                "unknown-value");
    }
}
