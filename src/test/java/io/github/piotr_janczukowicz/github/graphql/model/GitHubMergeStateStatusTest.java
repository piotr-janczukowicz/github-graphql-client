package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubMergeStateStatusTest extends AbstractOpenStringEnumTest<GitHubMergeStateStatus> {

    GitHubMergeStateStatusTest() {
        super(
                GitHubMergeStateStatus.class,
                GitHubMergeStateStatus::of,
                GitHubMergeStateStatus::value,
                "unknown-value",
                GitHubMergeStateStatus.UNRECOGNIZED);
    }
}
