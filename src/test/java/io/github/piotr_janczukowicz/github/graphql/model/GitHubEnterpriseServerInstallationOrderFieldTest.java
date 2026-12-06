package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubEnterpriseServerInstallationOrderFieldTest
        extends AbstractClosedStringEnumTest<GitHubEnterpriseServerInstallationOrderField> {

    GitHubEnterpriseServerInstallationOrderFieldTest() {
        super(
                GitHubEnterpriseServerInstallationOrderField.class,
                GitHubEnterpriseServerInstallationOrderField::of,
                GitHubEnterpriseServerInstallationOrderField::value,
                "unknown-value");
    }
}
