package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubTeamRepositoryOrderFieldTest extends AbstractClosedStringEnumTest<GitHubTeamRepositoryOrderField> {

    GitHubTeamRepositoryOrderFieldTest() {
        super(
                GitHubTeamRepositoryOrderField.class,
                GitHubTeamRepositoryOrderField::of,
                GitHubTeamRepositoryOrderField::value,
                "unknown-value");
    }
}
