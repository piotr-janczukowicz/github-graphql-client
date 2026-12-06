package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubStatusStateTest extends AbstractOpenStringEnumTest<GitHubStatusState> {

    GitHubStatusStateTest() {
        super(
                GitHubStatusState.class,
                GitHubStatusState::of,
                GitHubStatusState::value,
                "unknown-value",
                GitHubStatusState.UNRECOGNIZED);
    }
}
