package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPendingIssueSuggestionKindTest extends AbstractClosedStringEnumTest<GitHubPendingIssueSuggestionKind> {

    GitHubPendingIssueSuggestionKindTest() {
        super(
                GitHubPendingIssueSuggestionKind.class,
                GitHubPendingIssueSuggestionKind::of,
                GitHubPendingIssueSuggestionKind::value,
                "unknown-value");
    }
}
