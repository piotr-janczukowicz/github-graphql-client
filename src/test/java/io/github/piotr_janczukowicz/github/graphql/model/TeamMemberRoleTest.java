package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class TeamMemberRoleTest extends AbstractClosedStringEnumTest<TeamMemberRole> {

    TeamMemberRoleTest() {
        super(TeamMemberRole.class, TeamMemberRole::of, TeamMemberRole::value, "unknown-value");
    }
}
