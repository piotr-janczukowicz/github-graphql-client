package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCopilotCodeReviewSourceKindTest extends AbstractOpenStringEnumTest<GitHubCopilotCodeReviewSourceKind> {

    GitHubCopilotCodeReviewSourceKindTest() {
        super(
                GitHubCopilotCodeReviewSourceKind.class,
                GitHubCopilotCodeReviewSourceKind::of,
                GitHubCopilotCodeReviewSourceKind::value,
                "unknown-value",
                GitHubCopilotCodeReviewSourceKind.UNRECOGNIZED);
    }
}
