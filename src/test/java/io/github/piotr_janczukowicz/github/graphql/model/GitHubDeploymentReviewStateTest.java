package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDeploymentReviewStateTest extends AbstractOpenStringEnumTest<GitHubDeploymentReviewState> {

    GitHubDeploymentReviewStateTest() {
        super(
                GitHubDeploymentReviewState.class,
                GitHubDeploymentReviewState::of,
                GitHubDeploymentReviewState::value,
                "unknown-value",
                GitHubDeploymentReviewState.UNRECOGNIZED);
    }
}
