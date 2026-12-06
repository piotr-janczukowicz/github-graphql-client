package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSponsorsListingFeaturedItemFeatureableTypeTest
        extends AbstractClosedStringEnumTest<GitHubSponsorsListingFeaturedItemFeatureableType> {

    GitHubSponsorsListingFeaturedItemFeatureableTypeTest() {
        super(
                GitHubSponsorsListingFeaturedItemFeatureableType.class,
                GitHubSponsorsListingFeaturedItemFeatureableType::of,
                GitHubSponsorsListingFeaturedItemFeatureableType::value,
                "unknown-value");
    }
}
