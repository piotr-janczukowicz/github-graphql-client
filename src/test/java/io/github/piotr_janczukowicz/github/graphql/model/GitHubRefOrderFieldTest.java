package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRefOrderFieldTest extends AbstractClosedStringEnumTest<GitHubRefOrderField> {

    GitHubRefOrderFieldTest() {
        super(GitHubRefOrderField.class, GitHubRefOrderField::of, GitHubRefOrderField::value, "unknown-value");
    }
}
