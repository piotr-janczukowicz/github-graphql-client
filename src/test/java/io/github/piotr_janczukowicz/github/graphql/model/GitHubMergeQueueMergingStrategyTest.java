package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubMergeQueueMergingStrategyTest extends AbstractOpenStringEnumTest<GitHubMergeQueueMergingStrategy> {

    GitHubMergeQueueMergingStrategyTest() {
        super(
                GitHubMergeQueueMergingStrategy.class,
                GitHubMergeQueueMergingStrategy::of,
                GitHubMergeQueueMergingStrategy::value,
                "unknown-value",
                GitHubMergeQueueMergingStrategy.UNRECOGNIZED);
    }
}
