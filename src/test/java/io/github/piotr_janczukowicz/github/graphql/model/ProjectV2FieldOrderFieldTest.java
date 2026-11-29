package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class ProjectV2FieldOrderFieldTest extends AbstractClosedStringEnumTest<ProjectV2FieldOrderField> {

    ProjectV2FieldOrderFieldTest() {
        super(
                ProjectV2FieldOrderField.class,
                ProjectV2FieldOrderField::of,
                ProjectV2FieldOrderField::value,
                "unknown-value");
    }
}
