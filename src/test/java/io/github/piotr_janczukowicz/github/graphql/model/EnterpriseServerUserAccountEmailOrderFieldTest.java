package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class EnterpriseServerUserAccountEmailOrderFieldTest
        extends AbstractClosedStringEnumTest<EnterpriseServerUserAccountEmailOrderField> {

    EnterpriseServerUserAccountEmailOrderFieldTest() {
        super(
                EnterpriseServerUserAccountEmailOrderField.class,
                EnterpriseServerUserAccountEmailOrderField::of,
                EnterpriseServerUserAccountEmailOrderField::value,
                "unknown-value");
    }
}
