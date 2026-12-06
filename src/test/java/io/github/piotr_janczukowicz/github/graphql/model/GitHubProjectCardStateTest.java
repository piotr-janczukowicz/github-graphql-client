package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubProjectCardStateTest extends AbstractOpenStringEnumTest<GitHubProjectCardState> {

    GitHubProjectCardStateTest() {
        super(
                GitHubProjectCardState.class,
                GitHubProjectCardState::of,
                GitHubProjectCardState::value,
                "unknown-value",
                GitHubProjectCardState.UNRECOGNIZED);
    }
}
