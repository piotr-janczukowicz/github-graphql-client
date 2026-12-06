package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubIssueFieldUpdateOperationTest extends AbstractClosedStringEnumTest<GitHubIssueFieldUpdateOperation> {

    GitHubIssueFieldUpdateOperationTest() {
        super(
                GitHubIssueFieldUpdateOperation.class,
                GitHubIssueFieldUpdateOperation::of,
                GitHubIssueFieldUpdateOperation::value,
                "unknown-value");
    }
}
