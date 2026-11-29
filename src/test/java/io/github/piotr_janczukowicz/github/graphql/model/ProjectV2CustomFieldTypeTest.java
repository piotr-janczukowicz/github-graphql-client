package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class ProjectV2CustomFieldTypeTest extends AbstractClosedStringEnumTest<ProjectV2CustomFieldType> {

    ProjectV2CustomFieldTypeTest() {
        super(
                ProjectV2CustomFieldType.class,
                ProjectV2CustomFieldType::of,
                ProjectV2CustomFieldType::value,
                "unknown-value");
    }
}
