package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubGistOrderFieldTest extends AbstractClosedStringEnumTest<GitHubGistOrderField> {

    GitHubGistOrderFieldTest() {
        super(GitHubGistOrderField.class, GitHubGistOrderField::of, GitHubGistOrderField::value, "unknown-value");
    }
}
