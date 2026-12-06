package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubProjectV2ItemOrderFieldTest extends AbstractClosedStringEnumTest<GitHubProjectV2ItemOrderField> {

    GitHubProjectV2ItemOrderFieldTest() {
        super(
                GitHubProjectV2ItemOrderField.class,
                GitHubProjectV2ItemOrderField::of,
                GitHubProjectV2ItemOrderField::value,
                "unknown-value");
    }
}
