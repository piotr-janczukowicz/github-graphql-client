package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class OrganizationMigrationStateTest extends AbstractOpenStringEnumTest<OrganizationMigrationState> {

    OrganizationMigrationStateTest() {
        super(
                OrganizationMigrationState.class,
                OrganizationMigrationState::of,
                OrganizationMigrationState::value,
                "unknown-value",
                OrganizationMigrationState.UNRECOGNIZED);
    }
}
