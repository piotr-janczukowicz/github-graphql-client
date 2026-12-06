package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPullRequestReviewDecisionTest extends AbstractOpenStringEnumTest<GitHubPullRequestReviewDecision> {

    GitHubPullRequestReviewDecisionTest() {
        super(
                GitHubPullRequestReviewDecision.class,
                GitHubPullRequestReviewDecision::of,
                GitHubPullRequestReviewDecision::value,
                "unknown-value",
                GitHubPullRequestReviewDecision.UNRECOGNIZED);
    }
}
