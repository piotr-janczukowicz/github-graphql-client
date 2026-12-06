package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubEnterpriseServerUserAccountsUploadOrderFieldTest
        extends AbstractClosedStringEnumTest<GitHubEnterpriseServerUserAccountsUploadOrderField> {

    GitHubEnterpriseServerUserAccountsUploadOrderFieldTest() {
        super(
                GitHubEnterpriseServerUserAccountsUploadOrderField.class,
                GitHubEnterpriseServerUserAccountsUploadOrderField::of,
                GitHubEnterpriseServerUserAccountsUploadOrderField::value,
                "unknown-value");
    }
}
