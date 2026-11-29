package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class RepositoryMigrationOrderFieldTest extends AbstractClosedStringEnumTest<RepositoryMigrationOrderField> {

    RepositoryMigrationOrderFieldTest() {
        super(
                RepositoryMigrationOrderField.class,
                RepositoryMigrationOrderField::of,
                RepositoryMigrationOrderField::value,
                "unknown-value");
    }
}
