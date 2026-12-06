package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubEnterpriseServerUserAccountEmailOrderFieldTest
        extends AbstractClosedStringEnumTest<GitHubEnterpriseServerUserAccountEmailOrderField> {

    GitHubEnterpriseServerUserAccountEmailOrderFieldTest() {
        super(
                GitHubEnterpriseServerUserAccountEmailOrderField.class,
                GitHubEnterpriseServerUserAccountEmailOrderField::of,
                GitHubEnterpriseServerUserAccountEmailOrderField::value,
                "unknown-value");
    }
}
