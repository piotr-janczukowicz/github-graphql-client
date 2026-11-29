package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class TeamRoleTest extends AbstractClosedStringEnumTest<TeamRole> {

    TeamRoleTest() {
        super(TeamRole.class, TeamRole::of, TeamRole::value, "unknown-value");
    }
}
