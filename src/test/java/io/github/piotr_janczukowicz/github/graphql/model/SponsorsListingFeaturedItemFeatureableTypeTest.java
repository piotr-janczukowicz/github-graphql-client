package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class SponsorsListingFeaturedItemFeatureableTypeTest
        extends AbstractClosedStringEnumTest<SponsorsListingFeaturedItemFeatureableType> {

    SponsorsListingFeaturedItemFeatureableTypeTest() {
        super(
                SponsorsListingFeaturedItemFeatureableType.class,
                SponsorsListingFeaturedItemFeatureableType::of,
                SponsorsListingFeaturedItemFeatureableType::value,
                "unknown-value");
    }
}
