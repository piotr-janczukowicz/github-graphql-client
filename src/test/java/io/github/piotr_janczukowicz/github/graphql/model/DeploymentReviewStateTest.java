package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class DeploymentReviewStateTest extends AbstractOpenStringEnumTest<DeploymentReviewState> {

    DeploymentReviewStateTest() {
        super(
                DeploymentReviewState.class,
                DeploymentReviewState::of,
                DeploymentReviewState::value,
                "unknown-value",
                DeploymentReviewState.UNRECOGNIZED);
    }
}
