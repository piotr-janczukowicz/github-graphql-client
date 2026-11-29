package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class ProjectV2ItemTypeTest extends AbstractOpenStringEnumTest<ProjectV2ItemType> {

    ProjectV2ItemTypeTest() {
        super(
                ProjectV2ItemType.class,
                ProjectV2ItemType::of,
                ProjectV2ItemType::value,
                "unknown-value",
                ProjectV2ItemType.UNRECOGNIZED);
    }
}
