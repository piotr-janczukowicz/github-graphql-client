package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class WorkflowRunOrderFieldTest extends AbstractClosedStringEnumTest<WorkflowRunOrderField> {

    WorkflowRunOrderFieldTest() {
        super(WorkflowRunOrderField.class, WorkflowRunOrderField::of, WorkflowRunOrderField::value, "unknown-value");
    }
}
