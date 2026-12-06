package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrganizationInvitationRoleTest extends AbstractOpenStringEnumTest<GitHubOrganizationInvitationRole> {

    GitHubOrganizationInvitationRoleTest() {
        super(
                GitHubOrganizationInvitationRole.class,
                GitHubOrganizationInvitationRole::of,
                GitHubOrganizationInvitationRole::value,
                "unknown-value",
                GitHubOrganizationInvitationRole.UNRECOGNIZED);
    }
}
