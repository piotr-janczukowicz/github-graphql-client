package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubDeploymentOrderFieldTest extends AbstractClosedStringEnumTest<GitHubDeploymentOrderField> {

    GitHubDeploymentOrderFieldTest() {
        super(
                GitHubDeploymentOrderField.class,
                GitHubDeploymentOrderField::of,
                GitHubDeploymentOrderField::value,
                "unknown-value");
    }
}
