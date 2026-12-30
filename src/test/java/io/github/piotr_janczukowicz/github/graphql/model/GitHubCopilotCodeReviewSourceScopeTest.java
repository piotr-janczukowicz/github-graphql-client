package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCopilotCodeReviewSourceScopeTest extends AbstractOpenStringEnumTest<GitHubCopilotCodeReviewSourceScope> {

    GitHubCopilotCodeReviewSourceScopeTest() {
        super(
                GitHubCopilotCodeReviewSourceScope.class,
                GitHubCopilotCodeReviewSourceScope::of,
                GitHubCopilotCodeReviewSourceScope::value,
                "unknown-value",
                GitHubCopilotCodeReviewSourceScope.UNRECOGNIZED);
    }
}
