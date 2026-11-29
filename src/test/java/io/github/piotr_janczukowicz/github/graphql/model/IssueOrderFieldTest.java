package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class IssueOrderFieldTest extends AbstractClosedStringEnumTest<IssueOrderField> {

    IssueOrderFieldTest() {
        super(IssueOrderField.class, IssueOrderField::of, IssueOrderField::value, "unknown-value");
    }
}
