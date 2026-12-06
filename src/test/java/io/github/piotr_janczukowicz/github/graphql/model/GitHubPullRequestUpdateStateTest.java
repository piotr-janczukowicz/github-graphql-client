package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPullRequestUpdateStateTest extends AbstractClosedStringEnumTest<GitHubPullRequestUpdateState> {

    GitHubPullRequestUpdateStateTest() {
        super(
                GitHubPullRequestUpdateState.class,
                GitHubPullRequestUpdateState::of,
                GitHubPullRequestUpdateState::value,
                "unknown-value");
    }
}
