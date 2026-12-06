package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRepositoryContributionTypeTest extends AbstractClosedStringEnumTest<GitHubRepositoryContributionType> {

    GitHubRepositoryContributionTypeTest() {
        super(
                GitHubRepositoryContributionType.class,
                GitHubRepositoryContributionType::of,
                GitHubRepositoryContributionType::value,
                "unknown-value");
    }
}
