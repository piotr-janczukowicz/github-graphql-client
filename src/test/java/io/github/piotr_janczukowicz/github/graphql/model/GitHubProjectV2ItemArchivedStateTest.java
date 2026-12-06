package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubProjectV2ItemArchivedStateTest extends AbstractClosedStringEnumTest<GitHubProjectV2ItemArchivedState> {

    GitHubProjectV2ItemArchivedStateTest() {
        super(
                GitHubProjectV2ItemArchivedState.class,
                GitHubProjectV2ItemArchivedState::of,
                GitHubProjectV2ItemArchivedState::value,
                "unknown-value");
    }
}
