package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRequestableCheckStatusStateTest extends AbstractClosedStringEnumTest<GitHubRequestableCheckStatusState> {

    GitHubRequestableCheckStatusStateTest() {
        super(
                GitHubRequestableCheckStatusState.class,
                GitHubRequestableCheckStatusState::of,
                GitHubRequestableCheckStatusState::value,
                "unknown-value");
    }
}
