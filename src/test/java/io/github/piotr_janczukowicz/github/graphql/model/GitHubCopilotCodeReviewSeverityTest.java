package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCopilotCodeReviewSeverityTest extends AbstractOpenStringEnumTest<GitHubCopilotCodeReviewSeverity> {

    GitHubCopilotCodeReviewSeverityTest() {
        super(
                GitHubCopilotCodeReviewSeverity.class,
                GitHubCopilotCodeReviewSeverity::of,
                GitHubCopilotCodeReviewSeverity::value,
                "unknown-value",
                GitHubCopilotCodeReviewSeverity.UNRECOGNIZED);
    }
}
