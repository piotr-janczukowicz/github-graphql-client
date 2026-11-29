package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class EnterpriseTeamOrganizationSelectionTypeTest
        extends AbstractOpenStringEnumTest<EnterpriseTeamOrganizationSelectionType> {

    EnterpriseTeamOrganizationSelectionTypeTest() {
        super(
                EnterpriseTeamOrganizationSelectionType.class,
                EnterpriseTeamOrganizationSelectionType::of,
                EnterpriseTeamOrganizationSelectionType::value,
                "unknown-value",
                EnterpriseTeamOrganizationSelectionType.UNRECOGNIZED);
    }
}
