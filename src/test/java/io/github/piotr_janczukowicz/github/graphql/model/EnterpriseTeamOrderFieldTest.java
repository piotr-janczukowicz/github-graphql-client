package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class EnterpriseTeamOrderFieldTest extends AbstractClosedStringEnumTest<EnterpriseTeamOrderField> {

    EnterpriseTeamOrderFieldTest() {
        super(
                EnterpriseTeamOrderField.class,
                EnterpriseTeamOrderField::of,
                EnterpriseTeamOrderField::value,
                "unknown-value");
    }
}
