package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class EnterpriseServerUserAccountOrderFieldTest
        extends AbstractClosedStringEnumTest<EnterpriseServerUserAccountOrderField> {

    EnterpriseServerUserAccountOrderFieldTest() {
        super(
                EnterpriseServerUserAccountOrderField.class,
                EnterpriseServerUserAccountOrderField::of,
                EnterpriseServerUserAccountOrderField::value,
                "unknown-value");
    }
}
