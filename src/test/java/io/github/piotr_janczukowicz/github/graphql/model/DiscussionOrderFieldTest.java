package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class DiscussionOrderFieldTest extends AbstractClosedStringEnumTest<DiscussionOrderField> {

    DiscussionOrderFieldTest() {
        super(DiscussionOrderField.class, DiscussionOrderField::of, DiscussionOrderField::value, "unknown-value");
    }
}
