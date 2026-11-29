package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class TrackedIssueStatesTest extends AbstractClosedStringEnumTest<TrackedIssueStates> {

    TrackedIssueStatesTest() {
        super(TrackedIssueStates.class, TrackedIssueStates::of, TrackedIssueStates::value, "unknown-value");
    }
}
