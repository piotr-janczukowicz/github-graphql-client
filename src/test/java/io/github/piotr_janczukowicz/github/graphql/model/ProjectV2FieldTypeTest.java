package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class ProjectV2FieldTypeTest extends AbstractOpenStringEnumTest<ProjectV2FieldType> {

    ProjectV2FieldTypeTest() {
        super(
                ProjectV2FieldType.class,
                ProjectV2FieldType::of,
                ProjectV2FieldType::value,
                "unknown-value",
                ProjectV2FieldType.UNRECOGNIZED);
    }
}
