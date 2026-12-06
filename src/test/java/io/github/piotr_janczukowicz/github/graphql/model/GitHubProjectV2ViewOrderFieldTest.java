package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubProjectV2ViewOrderFieldTest extends AbstractClosedStringEnumTest<GitHubProjectV2ViewOrderField> {

    GitHubProjectV2ViewOrderFieldTest() {
        super(
                GitHubProjectV2ViewOrderField.class,
                GitHubProjectV2ViewOrderField::of,
                GitHubProjectV2ViewOrderField::value,
                "unknown-value");
    }
}
