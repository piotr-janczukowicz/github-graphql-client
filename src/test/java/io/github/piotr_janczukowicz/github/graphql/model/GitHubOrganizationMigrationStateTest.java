package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrganizationMigrationStateTest extends AbstractOpenStringEnumTest<GitHubOrganizationMigrationState> {

    GitHubOrganizationMigrationStateTest() {
        super(
                GitHubOrganizationMigrationState.class,
                GitHubOrganizationMigrationState::of,
                GitHubOrganizationMigrationState::value,
                "unknown-value",
                GitHubOrganizationMigrationState.UNRECOGNIZED);
    }
}
