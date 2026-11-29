package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class MergeQueueEntryStateTest extends AbstractOpenStringEnumTest<MergeQueueEntryState> {

    MergeQueueEntryStateTest() {
        super(
                MergeQueueEntryState.class,
                MergeQueueEntryState::of,
                MergeQueueEntryState::value,
                "unknown-value",
                MergeQueueEntryState.UNRECOGNIZED);
    }
}
