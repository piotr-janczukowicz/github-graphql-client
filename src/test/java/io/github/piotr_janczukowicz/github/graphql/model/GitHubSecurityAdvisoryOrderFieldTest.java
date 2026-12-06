package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSecurityAdvisoryOrderFieldTest extends AbstractClosedStringEnumTest<GitHubSecurityAdvisoryOrderField> {

    GitHubSecurityAdvisoryOrderFieldTest() {
        super(
                GitHubSecurityAdvisoryOrderField.class,
                GitHubSecurityAdvisoryOrderField::of,
                GitHubSecurityAdvisoryOrderField::value,
                "unknown-value");
    }
}
