package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class MergeableStateTest extends AbstractOpenStringEnumTest<MergeableState> {

    MergeableStateTest() {
        super(
                MergeableState.class,
                MergeableState::of,
                MergeableState::value,
                "unknown-value",
                MergeableState.UNRECOGNIZED);
    }
}
