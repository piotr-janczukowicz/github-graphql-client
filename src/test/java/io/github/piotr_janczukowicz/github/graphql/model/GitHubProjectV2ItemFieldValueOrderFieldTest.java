package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubProjectV2ItemFieldValueOrderFieldTest
        extends AbstractClosedStringEnumTest<GitHubProjectV2ItemFieldValueOrderField> {

    GitHubProjectV2ItemFieldValueOrderFieldTest() {
        super(
                GitHubProjectV2ItemFieldValueOrderField.class,
                GitHubProjectV2ItemFieldValueOrderField::of,
                GitHubProjectV2ItemFieldValueOrderField::value,
                "unknown-value");
    }
}
