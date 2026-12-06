package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationMemberRoleTest extends AbstractClosedStringEnumTest<GitHubOrganizationMemberRole> {

    GitHubOrganizationMemberRoleTest() {
        super(
                GitHubOrganizationMemberRole.class,
                GitHubOrganizationMemberRole::of,
                GitHubOrganizationMemberRole::value,
                "unknown-value");
    }
}
