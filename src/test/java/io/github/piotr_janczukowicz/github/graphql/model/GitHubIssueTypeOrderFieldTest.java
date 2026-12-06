package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubIssueTypeOrderFieldTest extends AbstractClosedStringEnumTest<GitHubIssueTypeOrderField> {

    GitHubIssueTypeOrderFieldTest() {
        super(
                GitHubIssueTypeOrderField.class,
                GitHubIssueTypeOrderField::of,
                GitHubIssueTypeOrderField::value,
                "unknown-value");
    }
}
