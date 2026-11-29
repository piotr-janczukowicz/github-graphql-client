package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class PullRequestOrderFieldTest extends AbstractClosedStringEnumTest<PullRequestOrderField> {

    PullRequestOrderFieldTest() {
        super(PullRequestOrderField.class, PullRequestOrderField::of, PullRequestOrderField::value, "unknown-value");
    }
}
