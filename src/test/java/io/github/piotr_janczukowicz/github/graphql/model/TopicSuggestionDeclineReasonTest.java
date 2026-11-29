package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class TopicSuggestionDeclineReasonTest extends AbstractClosedStringEnumTest<TopicSuggestionDeclineReason> {

    TopicSuggestionDeclineReasonTest() {
        super(
                TopicSuggestionDeclineReason.class,
                TopicSuggestionDeclineReason::of,
                TopicSuggestionDeclineReason::value,
                "unknown-value");
    }
}
