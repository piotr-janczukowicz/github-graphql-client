package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDeploymentStateTest extends AbstractOpenStringEnumTest<GitHubDeploymentState> {

    GitHubDeploymentStateTest() {
        super(
                GitHubDeploymentState.class,
                GitHubDeploymentState::of,
                GitHubDeploymentState::value,
                "unknown-value",
                GitHubDeploymentState.UNRECOGNIZED);
    }
}
