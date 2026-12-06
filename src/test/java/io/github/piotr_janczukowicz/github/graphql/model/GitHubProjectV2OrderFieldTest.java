package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubProjectV2OrderFieldTest extends AbstractClosedStringEnumTest<GitHubProjectV2OrderField> {

    GitHubProjectV2OrderFieldTest() {
        super(
                GitHubProjectV2OrderField.class,
                GitHubProjectV2OrderField::of,
                GitHubProjectV2OrderField::value,
                "unknown-value");
    }
}
