package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class PinnedIssueFieldOrderFieldTest extends AbstractClosedStringEnumTest<PinnedIssueFieldOrderField> {

    PinnedIssueFieldOrderFieldTest() {
        super(
                PinnedIssueFieldOrderField.class,
                PinnedIssueFieldOrderField::of,
                PinnedIssueFieldOrderField::value,
                "unknown-value");
    }
}
