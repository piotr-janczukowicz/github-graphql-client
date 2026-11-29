package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class SavedReplyOrderFieldTest extends AbstractClosedStringEnumTest<SavedReplyOrderField> {

    SavedReplyOrderFieldTest() {
        super(SavedReplyOrderField.class, SavedReplyOrderField::of, SavedReplyOrderField::value, "unknown-value");
    }
}
