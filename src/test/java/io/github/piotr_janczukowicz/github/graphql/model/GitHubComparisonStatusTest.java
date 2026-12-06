package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubComparisonStatusTest extends AbstractOpenStringEnumTest<GitHubComparisonStatus> {

    GitHubComparisonStatusTest() {
        super(
                GitHubComparisonStatus.class,
                GitHubComparisonStatus::of,
                GitHubComparisonStatus::value,
                "unknown-value",
                GitHubComparisonStatus.UNRECOGNIZED);
    }
}
