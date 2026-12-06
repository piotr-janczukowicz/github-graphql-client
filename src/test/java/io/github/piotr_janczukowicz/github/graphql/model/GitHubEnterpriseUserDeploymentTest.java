package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubEnterpriseUserDeploymentTest extends AbstractClosedStringEnumTest<GitHubEnterpriseUserDeployment> {

    GitHubEnterpriseUserDeploymentTest() {
        super(
                GitHubEnterpriseUserDeployment.class,
                GitHubEnterpriseUserDeployment::of,
                GitHubEnterpriseUserDeployment::value,
                "unknown-value");
    }
}
