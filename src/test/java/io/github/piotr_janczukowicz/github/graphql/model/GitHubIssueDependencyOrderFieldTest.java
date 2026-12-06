package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubIssueDependencyOrderFieldTest extends AbstractClosedStringEnumTest<GitHubIssueDependencyOrderField> {

    GitHubIssueDependencyOrderFieldTest() {
        super(
                GitHubIssueDependencyOrderField.class,
                GitHubIssueDependencyOrderField::of,
                GitHubIssueDependencyOrderField::value,
                "unknown-value");
    }
}
