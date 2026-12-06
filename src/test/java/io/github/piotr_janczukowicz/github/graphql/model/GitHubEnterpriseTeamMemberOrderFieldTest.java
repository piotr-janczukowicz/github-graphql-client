package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubEnterpriseTeamMemberOrderFieldTest
        extends AbstractClosedStringEnumTest<GitHubEnterpriseTeamMemberOrderField> {

    GitHubEnterpriseTeamMemberOrderFieldTest() {
        super(
                GitHubEnterpriseTeamMemberOrderField.class,
                GitHubEnterpriseTeamMemberOrderField::of,
                GitHubEnterpriseTeamMemberOrderField::value,
                "unknown-value");
    }
}
