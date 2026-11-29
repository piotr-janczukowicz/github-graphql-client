package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class MergeCommitMessageTest extends AbstractOpenStringEnumTest<MergeCommitMessage> {

    MergeCommitMessageTest() {
        super(
                MergeCommitMessage.class,
                MergeCommitMessage::of,
                MergeCommitMessage::value,
                "unknown-value",
                MergeCommitMessage.UNRECOGNIZED);
    }
}
