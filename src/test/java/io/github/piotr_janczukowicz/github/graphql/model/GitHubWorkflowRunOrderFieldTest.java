package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubWorkflowRunOrderFieldTest extends AbstractClosedStringEnumTest<GitHubWorkflowRunOrderField> {

    GitHubWorkflowRunOrderFieldTest() {
        super(
                GitHubWorkflowRunOrderField.class,
                GitHubWorkflowRunOrderField::of,
                GitHubWorkflowRunOrderField::value,
                "unknown-value");
    }
}
