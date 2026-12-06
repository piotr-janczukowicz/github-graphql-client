package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubTeamOrderFieldTest extends AbstractClosedStringEnumTest<GitHubTeamOrderField> {

    GitHubTeamOrderFieldTest() {
        super(GitHubTeamOrderField.class, GitHubTeamOrderField::of, GitHubTeamOrderField::value, "unknown-value");
    }
}
