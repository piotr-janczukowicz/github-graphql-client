package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubGistPrivacyTest extends AbstractClosedStringEnumTest<GitHubGistPrivacy> {

    GitHubGistPrivacyTest() {
        super(GitHubGistPrivacy.class, GitHubGistPrivacy::of, GitHubGistPrivacy::value, "unknown-value");
    }
}
