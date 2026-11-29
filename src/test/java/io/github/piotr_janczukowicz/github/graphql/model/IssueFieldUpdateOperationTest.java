package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class IssueFieldUpdateOperationTest extends AbstractClosedStringEnumTest<IssueFieldUpdateOperation> {

    IssueFieldUpdateOperationTest() {
        super(
                IssueFieldUpdateOperation.class,
                IssueFieldUpdateOperation::of,
                IssueFieldUpdateOperation::value,
                "unknown-value");
    }
}
