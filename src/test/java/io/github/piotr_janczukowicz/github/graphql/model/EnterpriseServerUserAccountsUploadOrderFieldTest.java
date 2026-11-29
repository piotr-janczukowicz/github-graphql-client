package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class EnterpriseServerUserAccountsUploadOrderFieldTest
        extends AbstractClosedStringEnumTest<EnterpriseServerUserAccountsUploadOrderField> {

    EnterpriseServerUserAccountsUploadOrderFieldTest() {
        super(
                EnterpriseServerUserAccountsUploadOrderField.class,
                EnterpriseServerUserAccountsUploadOrderField::of,
                EnterpriseServerUserAccountsUploadOrderField::value,
                "unknown-value");
    }
}
