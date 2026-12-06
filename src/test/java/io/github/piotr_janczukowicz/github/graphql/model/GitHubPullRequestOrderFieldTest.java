package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPullRequestOrderFieldTest extends AbstractClosedStringEnumTest<GitHubPullRequestOrderField> {

    GitHubPullRequestOrderFieldTest() {
        super(
                GitHubPullRequestOrderField.class,
                GitHubPullRequestOrderField::of,
                GitHubPullRequestOrderField::value,
                "unknown-value");
    }
}
