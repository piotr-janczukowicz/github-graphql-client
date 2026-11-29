package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class ReactionOrderFieldTest extends AbstractClosedStringEnumTest<ReactionOrderField> {

    ReactionOrderFieldTest() {
        super(ReactionOrderField.class, ReactionOrderField::of, ReactionOrderField::value, "unknown-value");
    }
}
