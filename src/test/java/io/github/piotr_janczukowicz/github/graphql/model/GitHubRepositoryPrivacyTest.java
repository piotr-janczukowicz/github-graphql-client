package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRepositoryPrivacyTest extends AbstractClosedStringEnumTest<GitHubRepositoryPrivacy> {

    GitHubRepositoryPrivacyTest() {
        super(
                GitHubRepositoryPrivacy.class,
                GitHubRepositoryPrivacy::of,
                GitHubRepositoryPrivacy::value,
                "unknown-value");
    }
}
