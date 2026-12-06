package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCopilotCodeReviewRunnerConfiguredByTest
        extends AbstractOpenStringEnumTest<GitHubCopilotCodeReviewRunnerConfiguredBy> {

    GitHubCopilotCodeReviewRunnerConfiguredByTest() {
        super(
                GitHubCopilotCodeReviewRunnerConfiguredBy.class,
                GitHubCopilotCodeReviewRunnerConfiguredBy::of,
                GitHubCopilotCodeReviewRunnerConfiguredBy::value,
                "unknown-value",
                GitHubCopilotCodeReviewRunnerConfiguredBy.UNRECOGNIZED);
    }
}
