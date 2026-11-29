package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class IssueFieldOrderFieldTest extends AbstractClosedStringEnumTest<IssueFieldOrderField> {

    IssueFieldOrderFieldTest() {
        super(IssueFieldOrderField.class, IssueFieldOrderField::of, IssueFieldOrderField::value, "unknown-value");
    }
}
