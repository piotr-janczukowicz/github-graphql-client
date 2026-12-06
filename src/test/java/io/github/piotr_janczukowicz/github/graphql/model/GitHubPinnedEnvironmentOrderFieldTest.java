package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPinnedEnvironmentOrderFieldTest extends AbstractClosedStringEnumTest<GitHubPinnedEnvironmentOrderField> {

    GitHubPinnedEnvironmentOrderFieldTest() {
        super(
                GitHubPinnedEnvironmentOrderField.class,
                GitHubPinnedEnvironmentOrderField::of,
                GitHubPinnedEnvironmentOrderField::value,
                "unknown-value");
    }
}
