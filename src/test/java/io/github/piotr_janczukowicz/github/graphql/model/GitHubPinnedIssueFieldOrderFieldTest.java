package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPinnedIssueFieldOrderFieldTest extends AbstractClosedStringEnumTest<GitHubPinnedIssueFieldOrderField> {

    GitHubPinnedIssueFieldOrderFieldTest() {
        super(
                GitHubPinnedIssueFieldOrderField.class,
                GitHubPinnedIssueFieldOrderField::of,
                GitHubPinnedIssueFieldOrderField::value,
                "unknown-value");
    }
}
