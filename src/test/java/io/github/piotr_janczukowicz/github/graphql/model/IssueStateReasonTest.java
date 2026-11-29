package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class IssueStateReasonTest extends AbstractOpenStringEnumTest<IssueStateReason> {

    IssueStateReasonTest() {
        super(
                IssueStateReason.class,
                IssueStateReason::of,
                IssueStateReason::value,
                "unknown-value",
                IssueStateReason.UNRECOGNIZED);
    }
}
