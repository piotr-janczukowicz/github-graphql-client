package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubReactionOrderFieldTest extends AbstractClosedStringEnumTest<GitHubReactionOrderField> {

    GitHubReactionOrderFieldTest() {
        super(
                GitHubReactionOrderField.class,
                GitHubReactionOrderField::of,
                GitHubReactionOrderField::value,
                "unknown-value");
    }
}
