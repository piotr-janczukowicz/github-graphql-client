package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCopilotCodeReviewEffortLevelTest extends AbstractOpenStringEnumTest<GitHubCopilotCodeReviewEffortLevel> {

    GitHubCopilotCodeReviewEffortLevelTest() {
        super(
                GitHubCopilotCodeReviewEffortLevel.class,
                GitHubCopilotCodeReviewEffortLevel::of,
                GitHubCopilotCodeReviewEffortLevel::value,
                "unknown-value",
                GitHubCopilotCodeReviewEffortLevel.UNRECOGNIZED);
    }
}
