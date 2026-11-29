package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class SquashMergeCommitMessageTest extends AbstractOpenStringEnumTest<SquashMergeCommitMessage> {

    SquashMergeCommitMessageTest() {
        super(
                SquashMergeCommitMessage.class,
                SquashMergeCommitMessage::of,
                SquashMergeCommitMessage::value,
                "unknown-value",
                SquashMergeCommitMessage.UNRECOGNIZED);
    }
}
