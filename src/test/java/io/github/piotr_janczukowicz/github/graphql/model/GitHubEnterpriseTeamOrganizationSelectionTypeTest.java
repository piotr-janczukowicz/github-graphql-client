package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnterpriseTeamOrganizationSelectionTypeTest
        extends AbstractOpenStringEnumTest<GitHubEnterpriseTeamOrganizationSelectionType> {

    GitHubEnterpriseTeamOrganizationSelectionTypeTest() {
        super(
                GitHubEnterpriseTeamOrganizationSelectionType.class,
                GitHubEnterpriseTeamOrganizationSelectionType::of,
                GitHubEnterpriseTeamOrganizationSelectionType::value,
                "unknown-value",
                GitHubEnterpriseTeamOrganizationSelectionType.UNRECOGNIZED);
    }
}
