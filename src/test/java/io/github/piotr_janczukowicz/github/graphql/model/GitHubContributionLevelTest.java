package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubContributionLevelTest extends AbstractOpenStringEnumTest<GitHubContributionLevel> {

    GitHubContributionLevelTest() {
        super(
                GitHubContributionLevel.class,
                GitHubContributionLevel::of,
                GitHubContributionLevel::value,
                "unknown-value",
                GitHubContributionLevel.UNRECOGNIZED);
    }
}
