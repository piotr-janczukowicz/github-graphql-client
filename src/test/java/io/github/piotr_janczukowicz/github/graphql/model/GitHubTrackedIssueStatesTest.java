package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubTrackedIssueStatesTest extends AbstractClosedStringEnumTest<GitHubTrackedIssueStates> {

    GitHubTrackedIssueStatesTest() {
        super(
                GitHubTrackedIssueStates.class,
                GitHubTrackedIssueStates::of,
                GitHubTrackedIssueStates::value,
                "unknown-value");
    }
}
