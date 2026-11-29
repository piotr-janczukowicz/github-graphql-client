package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class MilestoneOrderFieldTest extends AbstractClosedStringEnumTest<MilestoneOrderField> {

    MilestoneOrderFieldTest() {
        super(MilestoneOrderField.class, MilestoneOrderField::of, MilestoneOrderField::value, "unknown-value");
    }
}
