package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GistOrderFieldTest extends AbstractClosedStringEnumTest<GistOrderField> {

    GistOrderFieldTest() {
        super(GistOrderField.class, GistOrderField::of, GistOrderField::value, "unknown-value");
    }
}
