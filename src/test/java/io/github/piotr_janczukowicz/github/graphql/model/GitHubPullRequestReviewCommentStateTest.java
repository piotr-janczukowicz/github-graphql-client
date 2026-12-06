package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPullRequestReviewCommentStateTest extends AbstractOpenStringEnumTest<GitHubPullRequestReviewCommentState> {

    GitHubPullRequestReviewCommentStateTest() {
        super(
                GitHubPullRequestReviewCommentState.class,
                GitHubPullRequestReviewCommentState::of,
                GitHubPullRequestReviewCommentState::value,
                "unknown-value",
                GitHubPullRequestReviewCommentState.UNRECOGNIZED);
    }
}
