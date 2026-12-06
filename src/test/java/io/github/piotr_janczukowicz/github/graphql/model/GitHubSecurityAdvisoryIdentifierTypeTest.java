package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSecurityAdvisoryIdentifierTypeTest
        extends AbstractClosedStringEnumTest<GitHubSecurityAdvisoryIdentifierType> {

    GitHubSecurityAdvisoryIdentifierTypeTest() {
        super(
                GitHubSecurityAdvisoryIdentifierType.class,
                GitHubSecurityAdvisoryIdentifierType::of,
                GitHubSecurityAdvisoryIdentifierType::value,
                "unknown-value");
    }
}
