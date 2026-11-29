package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class IssueTypeOrderFieldTest extends AbstractClosedStringEnumTest<IssueTypeOrderField> {

    IssueTypeOrderFieldTest() {
        super(IssueTypeOrderField.class, IssueTypeOrderField::of, IssueTypeOrderField::value, "unknown-value");
    }
}
