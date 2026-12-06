package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubDiscussionOrderFieldTest extends AbstractClosedStringEnumTest<GitHubDiscussionOrderField> {

    GitHubDiscussionOrderFieldTest() {
        super(
                GitHubDiscussionOrderField.class,
                GitHubDiscussionOrderField::of,
                GitHubDiscussionOrderField::value,
                "unknown-value");
    }
}
