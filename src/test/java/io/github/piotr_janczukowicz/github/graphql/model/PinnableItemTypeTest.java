package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class PinnableItemTypeTest extends AbstractClosedStringEnumTest<PinnableItemType> {

    PinnableItemTypeTest() {
        super(PinnableItemType.class, PinnableItemType::of, PinnableItemType::value, "unknown-value");
    }
}
