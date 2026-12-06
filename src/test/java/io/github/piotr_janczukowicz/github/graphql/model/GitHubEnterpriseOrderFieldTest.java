package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubEnterpriseOrderFieldTest extends AbstractClosedStringEnumTest<GitHubEnterpriseOrderField> {

    GitHubEnterpriseOrderFieldTest() {
        super(
                GitHubEnterpriseOrderField.class,
                GitHubEnterpriseOrderField::of,
                GitHubEnterpriseOrderField::value,
                "unknown-value");
    }
}
