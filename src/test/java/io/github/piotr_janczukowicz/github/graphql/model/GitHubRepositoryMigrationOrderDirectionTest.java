package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRepositoryMigrationOrderDirectionTest
        extends AbstractClosedStringEnumTest<GitHubRepositoryMigrationOrderDirection> {

    GitHubRepositoryMigrationOrderDirectionTest() {
        super(
                GitHubRepositoryMigrationOrderDirection.class,
                GitHubRepositoryMigrationOrderDirection::of,
                GitHubRepositoryMigrationOrderDirection::value,
                "unknown-value");
    }
}
