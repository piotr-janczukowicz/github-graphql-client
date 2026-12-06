package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubLanguageOrderFieldTest extends AbstractClosedStringEnumTest<GitHubLanguageOrderField> {

    GitHubLanguageOrderFieldTest() {
        super(
                GitHubLanguageOrderField.class,
                GitHubLanguageOrderField::of,
                GitHubLanguageOrderField::value,
                "unknown-value");
    }
}
