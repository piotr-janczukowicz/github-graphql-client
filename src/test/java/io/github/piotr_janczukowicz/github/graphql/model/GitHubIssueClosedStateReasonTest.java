package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubIssueClosedStateReasonTest extends AbstractClosedStringEnumTest<GitHubIssueClosedStateReason> {

    GitHubIssueClosedStateReasonTest() {
        super(
                GitHubIssueClosedStateReason.class,
                GitHubIssueClosedStateReason::of,
                GitHubIssueClosedStateReason::value,
                "unknown-value");
    }
}
