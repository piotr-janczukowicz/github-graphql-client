package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class TeamMembershipTypeTest extends AbstractClosedStringEnumTest<TeamMembershipType> {

    TeamMembershipTypeTest() {
        super(TeamMembershipType.class, TeamMembershipType::of, TeamMembershipType::value, "unknown-value");
    }
}
