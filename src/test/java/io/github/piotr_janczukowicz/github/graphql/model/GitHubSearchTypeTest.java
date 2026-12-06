package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSearchTypeTest extends AbstractClosedStringEnumTest<GitHubSearchType> {

    GitHubSearchTypeTest() {
        super(GitHubSearchType.class, GitHubSearchType::of, GitHubSearchType::value, "unknown-value");
    }
}
