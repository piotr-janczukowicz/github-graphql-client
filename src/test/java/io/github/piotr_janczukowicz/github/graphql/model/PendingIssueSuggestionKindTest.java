package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class PendingIssueSuggestionKindTest extends AbstractClosedStringEnumTest<PendingIssueSuggestionKind> {

    PendingIssueSuggestionKindTest() {
        super(
                PendingIssueSuggestionKind.class,
                PendingIssueSuggestionKind::of,
                PendingIssueSuggestionKind::value,
                "unknown-value");
    }
}
