package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class ProjectCardArchivedStateTest extends AbstractClosedStringEnumTest<ProjectCardArchivedState> {

    ProjectCardArchivedStateTest() {
        super(
                ProjectCardArchivedState.class,
                ProjectCardArchivedState::of,
                ProjectCardArchivedState::value,
                "unknown-value");
    }
}
