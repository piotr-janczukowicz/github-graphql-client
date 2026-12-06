package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubFundingPlatformTest extends AbstractOpenStringEnumTest<GitHubFundingPlatform> {

    GitHubFundingPlatformTest() {
        super(
                GitHubFundingPlatform.class,
                GitHubFundingPlatform::of,
                GitHubFundingPlatform::value,
                "unknown-value",
                GitHubFundingPlatform.UNRECOGNIZED);
    }
}
