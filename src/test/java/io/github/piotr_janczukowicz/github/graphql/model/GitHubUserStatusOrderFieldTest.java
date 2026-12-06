package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUserStatusOrderFieldTest extends AbstractClosedStringEnumTest<GitHubUserStatusOrderField> {

    GitHubUserStatusOrderFieldTest() {
        super(
                GitHubUserStatusOrderField.class,
                GitHubUserStatusOrderField::of,
                GitHubUserStatusOrderField::value,
                "unknown-value");
    }
}
