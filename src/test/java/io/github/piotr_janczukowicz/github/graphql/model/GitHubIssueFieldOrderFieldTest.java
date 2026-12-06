package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubIssueFieldOrderFieldTest extends AbstractClosedStringEnumTest<GitHubIssueFieldOrderField> {

    GitHubIssueFieldOrderFieldTest() {
        super(
                GitHubIssueFieldOrderField.class,
                GitHubIssueFieldOrderField::of,
                GitHubIssueFieldOrderField::value,
                "unknown-value");
    }
}
