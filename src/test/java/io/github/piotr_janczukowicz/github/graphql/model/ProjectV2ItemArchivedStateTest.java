package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class ProjectV2ItemArchivedStateTest extends AbstractClosedStringEnumTest<ProjectV2ItemArchivedState> {

    ProjectV2ItemArchivedStateTest() {
        super(
                ProjectV2ItemArchivedState.class,
                ProjectV2ItemArchivedState::of,
                ProjectV2ItemArchivedState::value,
                "unknown-value");
    }
}
