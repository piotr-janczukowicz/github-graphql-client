package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class CommitContributionOrderFieldTest extends AbstractClosedStringEnumTest<CommitContributionOrderField> {

    CommitContributionOrderFieldTest() {
        super(
                CommitContributionOrderField.class,
                CommitContributionOrderField::of,
                CommitContributionOrderField::value,
                "unknown-value");
    }
}
