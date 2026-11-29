package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class DeploymentStateTest extends AbstractOpenStringEnumTest<DeploymentState> {

    DeploymentStateTest() {
        super(
                DeploymentState.class,
                DeploymentState::of,
                DeploymentState::value,
                "unknown-value",
                DeploymentState.UNRECOGNIZED);
    }
}
