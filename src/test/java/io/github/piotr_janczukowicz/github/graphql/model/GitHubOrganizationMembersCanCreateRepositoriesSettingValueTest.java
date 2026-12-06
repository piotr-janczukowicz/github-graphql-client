package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationMembersCanCreateRepositoriesSettingValueTest
        extends AbstractClosedStringEnumTest<GitHubOrganizationMembersCanCreateRepositoriesSettingValue> {

    GitHubOrganizationMembersCanCreateRepositoriesSettingValueTest() {
        super(
                GitHubOrganizationMembersCanCreateRepositoriesSettingValue.class,
                GitHubOrganizationMembersCanCreateRepositoriesSettingValue::of,
                GitHubOrganizationMembersCanCreateRepositoriesSettingValue::value,
                "unknown-value");
    }
}
