package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class ProjectCardStateTest extends AbstractOpenStringEnumTest<ProjectCardState> {

    ProjectCardStateTest() {
        super(
                ProjectCardState.class,
                ProjectCardState::of,
                ProjectCardState::value,
                "unknown-value",
                ProjectCardState.UNRECOGNIZED);
    }
}
