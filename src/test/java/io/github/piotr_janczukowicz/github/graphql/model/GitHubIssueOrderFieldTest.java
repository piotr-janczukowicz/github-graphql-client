package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubIssueOrderFieldTest extends AbstractClosedStringEnumTest<GitHubIssueOrderField> {

    GitHubIssueOrderFieldTest() {
        super(GitHubIssueOrderField.class, GitHubIssueOrderField::of, GitHubIssueOrderField::value, "unknown-value");
    }
}
