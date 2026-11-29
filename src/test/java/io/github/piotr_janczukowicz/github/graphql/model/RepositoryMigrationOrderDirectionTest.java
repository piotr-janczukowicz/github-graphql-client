package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class RepositoryMigrationOrderDirectionTest extends AbstractClosedStringEnumTest<RepositoryMigrationOrderDirection> {

    RepositoryMigrationOrderDirectionTest() {
        super(
                RepositoryMigrationOrderDirection.class,
                RepositoryMigrationOrderDirection::of,
                RepositoryMigrationOrderDirection::value,
                "unknown-value");
    }
}
