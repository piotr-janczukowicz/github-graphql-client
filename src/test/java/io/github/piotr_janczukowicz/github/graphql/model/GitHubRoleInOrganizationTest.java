package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRoleInOrganizationTest extends AbstractClosedStringEnumTest<GitHubRoleInOrganization> {

    GitHubRoleInOrganizationTest() {
        super(
                GitHubRoleInOrganization.class,
                GitHubRoleInOrganization::of,
                GitHubRoleInOrganization::value,
                "unknown-value");
    }
}
