package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class ProjectV2RolesTest extends AbstractClosedStringEnumTest<ProjectV2Roles> {

    ProjectV2RolesTest() {
        super(ProjectV2Roles.class, ProjectV2Roles::of, ProjectV2Roles::value, "unknown-value");
    }
}
