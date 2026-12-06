package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubProjectCardArchivedStateTest extends AbstractClosedStringEnumTest<GitHubProjectCardArchivedState> {

    GitHubProjectCardArchivedStateTest() {
        super(
                GitHubProjectCardArchivedState.class,
                GitHubProjectCardArchivedState::of,
                GitHubProjectCardArchivedState::value,
                "unknown-value");
    }
}
