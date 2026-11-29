package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class IssueCommentOrderFieldTest extends AbstractClosedStringEnumTest<IssueCommentOrderField> {

    IssueCommentOrderFieldTest() {
        super(IssueCommentOrderField.class, IssueCommentOrderField::of, IssueCommentOrderField::value, "unknown-value");
    }
}
