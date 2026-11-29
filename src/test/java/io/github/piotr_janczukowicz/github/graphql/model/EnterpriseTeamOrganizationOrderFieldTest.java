package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class EnterpriseTeamOrganizationOrderFieldTest
        extends AbstractClosedStringEnumTest<EnterpriseTeamOrganizationOrderField> {

    EnterpriseTeamOrganizationOrderFieldTest() {
        super(
                EnterpriseTeamOrganizationOrderField.class,
                EnterpriseTeamOrganizationOrderField::of,
                EnterpriseTeamOrganizationOrderField::value,
                "unknown-value");
    }
}
