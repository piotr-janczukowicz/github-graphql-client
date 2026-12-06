package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubLabelOrderFieldTest extends AbstractClosedStringEnumTest<GitHubLabelOrderField> {

    GitHubLabelOrderFieldTest() {
        super(GitHubLabelOrderField.class, GitHubLabelOrderField::of, GitHubLabelOrderField::value, "unknown-value");
    }
}
