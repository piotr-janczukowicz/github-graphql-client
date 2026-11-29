package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class ProjectV2StatusUpdateOrderFieldTest extends AbstractClosedStringEnumTest<ProjectV2StatusUpdateOrderField> {

    ProjectV2StatusUpdateOrderFieldTest() {
        super(
                ProjectV2StatusUpdateOrderField.class,
                ProjectV2StatusUpdateOrderField::of,
                ProjectV2StatusUpdateOrderField::value,
                "unknown-value");
    }
}
