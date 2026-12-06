package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubTeamMemberOrderFieldTest extends AbstractClosedStringEnumTest<GitHubTeamMemberOrderField> {

    GitHubTeamMemberOrderFieldTest() {
        super(
                GitHubTeamMemberOrderField.class,
                GitHubTeamMemberOrderField::of,
                GitHubTeamMemberOrderField::value,
                "unknown-value");
    }
}
