package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class ProjectV2PermissionLevelTest extends AbstractClosedStringEnumTest<ProjectV2PermissionLevel> {

    ProjectV2PermissionLevelTest() {
        super(
                ProjectV2PermissionLevel.class,
                ProjectV2PermissionLevel::of,
                ProjectV2PermissionLevel::value,
                "unknown-value");
    }
}
