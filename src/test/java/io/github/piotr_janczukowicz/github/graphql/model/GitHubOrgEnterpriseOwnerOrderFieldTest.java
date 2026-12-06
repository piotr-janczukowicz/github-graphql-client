package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrgEnterpriseOwnerOrderFieldTest extends AbstractClosedStringEnumTest<GitHubOrgEnterpriseOwnerOrderField> {

    GitHubOrgEnterpriseOwnerOrderFieldTest() {
        super(
                GitHubOrgEnterpriseOwnerOrderField.class,
                GitHubOrgEnterpriseOwnerOrderField::of,
                GitHubOrgEnterpriseOwnerOrderField::value,
                "unknown-value");
    }
}
