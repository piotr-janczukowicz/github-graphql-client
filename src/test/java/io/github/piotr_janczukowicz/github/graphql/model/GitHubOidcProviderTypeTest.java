package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOidcProviderTypeTest extends AbstractOpenStringEnumTest<GitHubOidcProviderType> {

    GitHubOidcProviderTypeTest() {
        super(
                GitHubOidcProviderType.class,
                GitHubOidcProviderType::of,
                GitHubOidcProviderType::value,
                "unknown-value",
                GitHubOidcProviderType.UNRECOGNIZED);
    }
}
