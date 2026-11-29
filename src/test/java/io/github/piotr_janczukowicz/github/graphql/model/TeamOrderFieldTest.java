package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class TeamOrderFieldTest extends AbstractClosedStringEnumTest<TeamOrderField> {

    TeamOrderFieldTest() {
        super(TeamOrderField.class, TeamOrderField::of, TeamOrderField::value, "unknown-value");
    }
}
