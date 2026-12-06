package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubDiscussionCloseReasonTest extends AbstractClosedStringEnumTest<GitHubDiscussionCloseReason> {

    GitHubDiscussionCloseReasonTest() {
        super(
                GitHubDiscussionCloseReason.class,
                GitHubDiscussionCloseReason::of,
                GitHubDiscussionCloseReason::value,
                "unknown-value");
    }
}
