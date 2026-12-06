package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubTopicSuggestionDeclineReasonTest extends AbstractClosedStringEnumTest<GitHubTopicSuggestionDeclineReason> {

    GitHubTopicSuggestionDeclineReasonTest() {
        super(
                GitHubTopicSuggestionDeclineReason.class,
                GitHubTopicSuggestionDeclineReason::of,
                GitHubTopicSuggestionDeclineReason::value,
                "unknown-value");
    }
}
