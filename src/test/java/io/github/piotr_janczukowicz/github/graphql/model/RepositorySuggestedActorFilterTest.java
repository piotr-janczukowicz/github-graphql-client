package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class RepositorySuggestedActorFilterTest extends AbstractClosedStringEnumTest<RepositorySuggestedActorFilter> {

    RepositorySuggestedActorFilterTest() {
        super(
                RepositorySuggestedActorFilter.class,
                RepositorySuggestedActorFilter::of,
                RepositorySuggestedActorFilter::value,
                "unknown-value");
    }
}
