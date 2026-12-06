package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubProjectV2RolesTest extends AbstractClosedStringEnumTest<GitHubProjectV2Roles> {

    GitHubProjectV2RolesTest() {
        super(GitHubProjectV2Roles.class, GitHubProjectV2Roles::of, GitHubProjectV2Roles::value, "unknown-value");
    }
}
