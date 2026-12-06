package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubTeamMembershipTypeTest extends AbstractClosedStringEnumTest<GitHubTeamMembershipType> {

    GitHubTeamMembershipTypeTest() {
        super(
                GitHubTeamMembershipType.class,
                GitHubTeamMembershipType::of,
                GitHubTeamMembershipType::value,
                "unknown-value");
    }
}
