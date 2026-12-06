package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubProjectV2WorkflowsOrderFieldTest extends AbstractClosedStringEnumTest<GitHubProjectV2WorkflowsOrderField> {

    GitHubProjectV2WorkflowsOrderFieldTest() {
        super(
                GitHubProjectV2WorkflowsOrderField.class,
                GitHubProjectV2WorkflowsOrderField::of,
                GitHubProjectV2WorkflowsOrderField::value,
                "unknown-value");
    }
}
