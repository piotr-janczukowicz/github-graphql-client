package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubTeamRoleTest extends AbstractClosedStringEnumTest<GitHubTeamRole> {

    GitHubTeamRoleTest() {
        super(GitHubTeamRole.class, GitHubTeamRole::of, GitHubTeamRole::value, "unknown-value");
    }
}
