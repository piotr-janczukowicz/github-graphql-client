package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class MergeStateStatusTest extends AbstractOpenStringEnumTest<MergeStateStatus> {

    MergeStateStatusTest() {
        super(
                MergeStateStatus.class,
                MergeStateStatus::of,
                MergeStateStatus::value,
                "unknown-value",
                MergeStateStatus.UNRECOGNIZED);
    }
}
