package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class MergeQueueMergingStrategyTest extends AbstractOpenStringEnumTest<MergeQueueMergingStrategy> {

    MergeQueueMergingStrategyTest() {
        super(
                MergeQueueMergingStrategy.class,
                MergeQueueMergingStrategy::of,
                MergeQueueMergingStrategy::value,
                "unknown-value",
                MergeQueueMergingStrategy.UNRECOGNIZED);
    }
}
