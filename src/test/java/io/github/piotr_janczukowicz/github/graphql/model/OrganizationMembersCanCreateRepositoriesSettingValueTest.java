package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class OrganizationMembersCanCreateRepositoriesSettingValueTest
        extends AbstractClosedStringEnumTest<OrganizationMembersCanCreateRepositoriesSettingValue> {

    OrganizationMembersCanCreateRepositoriesSettingValueTest() {
        super(
                OrganizationMembersCanCreateRepositoriesSettingValue.class,
                OrganizationMembersCanCreateRepositoriesSettingValue::of,
                OrganizationMembersCanCreateRepositoriesSettingValue::value,
                "unknown-value");
    }
}
