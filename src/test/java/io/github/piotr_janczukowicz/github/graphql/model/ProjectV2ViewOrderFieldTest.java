package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class ProjectV2ViewOrderFieldTest extends AbstractClosedStringEnumTest<ProjectV2ViewOrderField> {

    ProjectV2ViewOrderFieldTest() {
        super(
                ProjectV2ViewOrderField.class,
                ProjectV2ViewOrderField::of,
                ProjectV2ViewOrderField::value,
                "unknown-value");
    }
}
