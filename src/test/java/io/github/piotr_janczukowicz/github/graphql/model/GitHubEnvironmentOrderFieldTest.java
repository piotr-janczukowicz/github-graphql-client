package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubEnvironmentOrderFieldTest extends AbstractClosedStringEnumTest<GitHubEnvironmentOrderField> {

    GitHubEnvironmentOrderFieldTest() {
        super(
                GitHubEnvironmentOrderField.class,
                GitHubEnvironmentOrderField::of,
                GitHubEnvironmentOrderField::value,
                "unknown-value");
    }
}
