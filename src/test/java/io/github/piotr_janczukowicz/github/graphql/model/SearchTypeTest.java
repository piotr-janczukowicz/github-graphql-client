package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class SearchTypeTest extends AbstractClosedStringEnumTest<SearchType> {

    SearchTypeTest() {
        super(SearchType.class, SearchType::of, SearchType::value, "unknown-value");
    }
}
