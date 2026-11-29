package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class WorkflowStateTest extends AbstractOpenStringEnumTest<WorkflowState> {

    WorkflowStateTest() {
        super(
                WorkflowState.class,
                WorkflowState::of,
                WorkflowState::value,
                "unknown-value",
                WorkflowState.UNRECOGNIZED);
    }
}
