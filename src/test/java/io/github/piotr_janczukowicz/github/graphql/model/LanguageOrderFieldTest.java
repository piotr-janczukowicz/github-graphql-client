package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class LanguageOrderFieldTest extends AbstractClosedStringEnumTest<LanguageOrderField> {

    LanguageOrderFieldTest() {
        super(LanguageOrderField.class, LanguageOrderField::of, LanguageOrderField::value, "unknown-value");
    }
}
