package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSavedReplyOrderFieldTest extends AbstractClosedStringEnumTest<GitHubSavedReplyOrderField> {

    GitHubSavedReplyOrderFieldTest() {
        super(
                GitHubSavedReplyOrderField.class,
                GitHubSavedReplyOrderField::of,
                GitHubSavedReplyOrderField::value,
                "unknown-value");
    }
}
