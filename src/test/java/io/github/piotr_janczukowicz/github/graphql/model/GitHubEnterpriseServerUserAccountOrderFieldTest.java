package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubEnterpriseServerUserAccountOrderFieldTest
        extends AbstractClosedStringEnumTest<GitHubEnterpriseServerUserAccountOrderField> {

    GitHubEnterpriseServerUserAccountOrderFieldTest() {
        super(
                GitHubEnterpriseServerUserAccountOrderField.class,
                GitHubEnterpriseServerUserAccountOrderField::of,
                GitHubEnterpriseServerUserAccountOrderField::value,
                "unknown-value");
    }
}
