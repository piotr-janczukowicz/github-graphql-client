package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubStarOrderFieldTest extends AbstractClosedStringEnumTest<GitHubStarOrderField> {

    GitHubStarOrderFieldTest() {
        super(GitHubStarOrderField.class, GitHubStarOrderField::of, GitHubStarOrderField::value, "unknown-value");
    }
}
