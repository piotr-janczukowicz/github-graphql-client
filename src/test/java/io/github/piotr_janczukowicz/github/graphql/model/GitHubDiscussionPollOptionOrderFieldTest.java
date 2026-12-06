package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubDiscussionPollOptionOrderFieldTest
        extends AbstractClosedStringEnumTest<GitHubDiscussionPollOptionOrderField> {

    GitHubDiscussionPollOptionOrderFieldTest() {
        super(
                GitHubDiscussionPollOptionOrderField.class,
                GitHubDiscussionPollOptionOrderField::of,
                GitHubDiscussionPollOptionOrderField::value,
                "unknown-value");
    }
}
