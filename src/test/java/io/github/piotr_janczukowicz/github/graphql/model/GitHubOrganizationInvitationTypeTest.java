package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrganizationInvitationTypeTest extends AbstractOpenStringEnumTest<GitHubOrganizationInvitationType> {

    GitHubOrganizationInvitationTypeTest() {
        super(
                GitHubOrganizationInvitationType.class,
                GitHubOrganizationInvitationType::of,
                GitHubOrganizationInvitationType::value,
                "unknown-value",
                GitHubOrganizationInvitationType.UNRECOGNIZED);
    }
}
