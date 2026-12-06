package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubProjectV2FieldOrderFieldTest extends AbstractClosedStringEnumTest<GitHubProjectV2FieldOrderField> {

    GitHubProjectV2FieldOrderFieldTest() {
        super(
                GitHubProjectV2FieldOrderField.class,
                GitHubProjectV2FieldOrderField::of,
                GitHubProjectV2FieldOrderField::value,
                "unknown-value");
    }
}
