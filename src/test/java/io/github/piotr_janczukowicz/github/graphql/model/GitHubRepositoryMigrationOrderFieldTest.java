package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRepositoryMigrationOrderFieldTest
        extends AbstractClosedStringEnumTest<GitHubRepositoryMigrationOrderField> {

    GitHubRepositoryMigrationOrderFieldTest() {
        super(
                GitHubRepositoryMigrationOrderField.class,
                GitHubRepositoryMigrationOrderField::of,
                GitHubRepositoryMigrationOrderField::value,
                "unknown-value");
    }
}
