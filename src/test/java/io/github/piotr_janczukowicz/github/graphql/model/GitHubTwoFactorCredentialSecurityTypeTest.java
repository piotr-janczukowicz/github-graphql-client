package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubTwoFactorCredentialSecurityTypeTest
        extends AbstractClosedStringEnumTest<GitHubTwoFactorCredentialSecurityType> {

    GitHubTwoFactorCredentialSecurityTypeTest() {
        super(
                GitHubTwoFactorCredentialSecurityType.class,
                GitHubTwoFactorCredentialSecurityType::of,
                GitHubTwoFactorCredentialSecurityType::value,
                "unknown-value");
    }
}
