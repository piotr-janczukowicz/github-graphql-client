package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubEnvironmentPinnedFilterFieldTest extends AbstractClosedStringEnumTest<GitHubEnvironmentPinnedFilterField> {

    GitHubEnvironmentPinnedFilterFieldTest() {
        super(
                GitHubEnvironmentPinnedFilterField.class,
                GitHubEnvironmentPinnedFilterField::of,
                GitHubEnvironmentPinnedFilterField::value,
                "unknown-value");
    }
}
