package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class EnterpriseTeamMemberOrderFieldTest extends AbstractClosedStringEnumTest<EnterpriseTeamMemberOrderField> {

    EnterpriseTeamMemberOrderFieldTest() {
        super(
                EnterpriseTeamMemberOrderField.class,
                EnterpriseTeamMemberOrderField::of,
                EnterpriseTeamMemberOrderField::value,
                "unknown-value");
    }
}
