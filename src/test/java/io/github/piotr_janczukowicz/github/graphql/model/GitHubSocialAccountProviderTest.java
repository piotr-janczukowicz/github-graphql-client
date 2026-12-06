package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSocialAccountProviderTest extends AbstractOpenStringEnumTest<GitHubSocialAccountProvider> {

    GitHubSocialAccountProviderTest() {
        super(
                GitHubSocialAccountProvider.class,
                GitHubSocialAccountProvider::of,
                GitHubSocialAccountProvider::value,
                "unknown-value",
                GitHubSocialAccountProvider.UNRECOGNIZED);
    }
}
