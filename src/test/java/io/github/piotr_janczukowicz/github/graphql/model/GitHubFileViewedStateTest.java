package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubFileViewedStateTest extends AbstractOpenStringEnumTest<GitHubFileViewedState> {

    GitHubFileViewedStateTest() {
        super(
                GitHubFileViewedState.class,
                GitHubFileViewedState::of,
                GitHubFileViewedState::value,
                "unknown-value",
                GitHubFileViewedState.UNRECOGNIZED);
    }
}
