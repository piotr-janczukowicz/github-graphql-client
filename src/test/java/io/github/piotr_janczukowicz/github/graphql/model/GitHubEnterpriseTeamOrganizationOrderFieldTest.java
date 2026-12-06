package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubEnterpriseTeamOrganizationOrderFieldTest
        extends AbstractClosedStringEnumTest<GitHubEnterpriseTeamOrganizationOrderField> {

    GitHubEnterpriseTeamOrganizationOrderFieldTest() {
        super(
                GitHubEnterpriseTeamOrganizationOrderField.class,
                GitHubEnterpriseTeamOrganizationOrderField::of,
                GitHubEnterpriseTeamOrganizationOrderField::value,
                "unknown-value");
    }
}
