package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class IssueClosedStateReasonTest extends AbstractClosedStringEnumTest<IssueClosedStateReason> {

    IssueClosedStateReasonTest() {
        super(IssueClosedStateReason.class, IssueClosedStateReason::of, IssueClosedStateReason::value, "unknown-value");
    }
}
