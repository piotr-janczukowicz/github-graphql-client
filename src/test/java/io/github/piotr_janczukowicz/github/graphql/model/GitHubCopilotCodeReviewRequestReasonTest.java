package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCopilotCodeReviewRequestReasonTest
        extends AbstractOpenStringEnumTest<GitHubCopilotCodeReviewRequestReason> {

    GitHubCopilotCodeReviewRequestReasonTest() {
        super(
                GitHubCopilotCodeReviewRequestReason.class,
                GitHubCopilotCodeReviewRequestReason::of,
                GitHubCopilotCodeReviewRequestReason::value,
                "unknown-value",
                GitHubCopilotCodeReviewRequestReason.UNRECOGNIZED);
    }
}
