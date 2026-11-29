package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class ProjectV2WorkflowsOrderFieldTest extends AbstractClosedStringEnumTest<ProjectV2WorkflowsOrderField> {

    ProjectV2WorkflowsOrderFieldTest() {
        super(
                ProjectV2WorkflowsOrderField.class,
                ProjectV2WorkflowsOrderField::of,
                ProjectV2WorkflowsOrderField::value,
                "unknown-value");
    }
}
