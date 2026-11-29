package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class TeamMemberOrderFieldTest extends AbstractClosedStringEnumTest<TeamMemberOrderField> {

    TeamMemberOrderFieldTest() {
        super(TeamMemberOrderField.class, TeamMemberOrderField::of, TeamMemberOrderField::value, "unknown-value");
    }
}
