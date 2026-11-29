package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class ProjectV2OrderFieldTest extends AbstractClosedStringEnumTest<ProjectV2OrderField> {

    ProjectV2OrderFieldTest() {
        super(ProjectV2OrderField.class, ProjectV2OrderField::of, ProjectV2OrderField::value, "unknown-value");
    }
}
