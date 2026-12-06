package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubIssueCommentOrderFieldTest extends AbstractClosedStringEnumTest<GitHubIssueCommentOrderField> {

    GitHubIssueCommentOrderFieldTest() {
        super(
                GitHubIssueCommentOrderField.class,
                GitHubIssueCommentOrderField::of,
                GitHubIssueCommentOrderField::value,
                "unknown-value");
    }
}
