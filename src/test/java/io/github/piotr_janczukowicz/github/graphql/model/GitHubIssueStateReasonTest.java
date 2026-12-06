package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubIssueStateReasonTest extends AbstractOpenStringEnumTest<GitHubIssueStateReason> {

    GitHubIssueStateReasonTest() {
        super(
                GitHubIssueStateReason.class,
                GitHubIssueStateReason::of,
                GitHubIssueStateReason::value,
                "unknown-value",
                GitHubIssueStateReason.UNRECOGNIZED);
    }
}
