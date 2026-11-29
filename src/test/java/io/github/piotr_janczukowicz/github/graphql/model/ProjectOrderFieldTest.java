package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class ProjectOrderFieldTest extends AbstractClosedStringEnumTest<ProjectOrderField> {

    ProjectOrderFieldTest() {
        super(ProjectOrderField.class, ProjectOrderField::of, ProjectOrderField::value, "unknown-value");
    }
}
