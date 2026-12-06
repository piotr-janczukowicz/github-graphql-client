package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubProjectV2StateTest extends AbstractClosedStringEnumTest<GitHubProjectV2State> {

    GitHubProjectV2StateTest() {
        super(GitHubProjectV2State.class, GitHubProjectV2State::of, GitHubProjectV2State::value, "unknown-value");
    }
}
