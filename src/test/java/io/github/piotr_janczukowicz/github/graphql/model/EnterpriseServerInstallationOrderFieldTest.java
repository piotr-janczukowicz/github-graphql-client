package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class EnterpriseServerInstallationOrderFieldTest
        extends AbstractClosedStringEnumTest<EnterpriseServerInstallationOrderField> {

    EnterpriseServerInstallationOrderFieldTest() {
        super(
                EnterpriseServerInstallationOrderField.class,
                EnterpriseServerInstallationOrderField::of,
                EnterpriseServerInstallationOrderField::value,
                "unknown-value");
    }
}
