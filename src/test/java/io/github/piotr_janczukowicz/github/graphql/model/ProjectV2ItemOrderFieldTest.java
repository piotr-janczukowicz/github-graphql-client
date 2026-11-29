package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class ProjectV2ItemOrderFieldTest extends AbstractClosedStringEnumTest<ProjectV2ItemOrderField> {

    ProjectV2ItemOrderFieldTest() {
        super(
                ProjectV2ItemOrderField.class,
                ProjectV2ItemOrderField::of,
                ProjectV2ItemOrderField::value,
                "unknown-value");
    }
}
