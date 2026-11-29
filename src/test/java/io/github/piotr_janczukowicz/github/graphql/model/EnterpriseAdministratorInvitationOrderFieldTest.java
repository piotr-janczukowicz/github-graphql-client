package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class EnterpriseAdministratorInvitationOrderFieldTest
        extends AbstractClosedStringEnumTest<EnterpriseAdministratorInvitationOrderField> {

    EnterpriseAdministratorInvitationOrderFieldTest() {
        super(
                EnterpriseAdministratorInvitationOrderField.class,
                EnterpriseAdministratorInvitationOrderField::of,
                EnterpriseAdministratorInvitationOrderField::value,
                "unknown-value");
    }
}
