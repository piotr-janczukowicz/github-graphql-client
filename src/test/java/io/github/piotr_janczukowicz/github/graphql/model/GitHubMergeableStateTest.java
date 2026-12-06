package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubMergeableStateTest extends AbstractOpenStringEnumTest<GitHubMergeableState> {

    GitHubMergeableStateTest() {
        super(
                GitHubMergeableState.class,
                GitHubMergeableState::of,
                GitHubMergeableState::value,
                "unknown-value",
                GitHubMergeableState.UNRECOGNIZED);
    }
}
