package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubEnterpriseTeamOrderFieldTest extends AbstractClosedStringEnumTest<GitHubEnterpriseTeamOrderField> {

    GitHubEnterpriseTeamOrderFieldTest() {
        super(
                GitHubEnterpriseTeamOrderField.class,
                GitHubEnterpriseTeamOrderField::of,
                GitHubEnterpriseTeamOrderField::value,
                "unknown-value");
    }
}
