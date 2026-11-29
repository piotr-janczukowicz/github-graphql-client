package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class FundingPlatformTest extends AbstractOpenStringEnumTest<FundingPlatform> {

    FundingPlatformTest() {
        super(
                FundingPlatform.class,
                FundingPlatform::of,
                FundingPlatform::value,
                "unknown-value",
                FundingPlatform.UNRECOGNIZED);
    }
}
