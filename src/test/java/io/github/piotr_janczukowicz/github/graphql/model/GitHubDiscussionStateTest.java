package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubDiscussionStateTest extends AbstractClosedStringEnumTest<GitHubDiscussionState> {

    GitHubDiscussionStateTest() {
        super(GitHubDiscussionState.class, GitHubDiscussionState::of, GitHubDiscussionState::value, "unknown-value");
    }
}
