package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class ProjectV2ItemFieldValueOrderFieldTest extends AbstractClosedStringEnumTest<ProjectV2ItemFieldValueOrderField> {

    ProjectV2ItemFieldValueOrderFieldTest() {
        super(
                ProjectV2ItemFieldValueOrderField.class,
                ProjectV2ItemFieldValueOrderField::of,
                ProjectV2ItemFieldValueOrderField::value,
                "unknown-value");
    }
}
