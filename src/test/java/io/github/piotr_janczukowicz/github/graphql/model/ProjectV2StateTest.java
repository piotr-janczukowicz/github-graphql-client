package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class ProjectV2StateTest extends AbstractClosedStringEnumTest<ProjectV2State> {

    ProjectV2StateTest() {
        super(ProjectV2State.class, ProjectV2State::of, ProjectV2State::value, "unknown-value");
    }
}
