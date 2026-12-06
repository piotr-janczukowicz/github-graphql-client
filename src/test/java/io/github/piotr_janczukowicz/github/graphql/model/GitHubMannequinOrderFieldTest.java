package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubMannequinOrderFieldTest extends AbstractClosedStringEnumTest<GitHubMannequinOrderField> {

    GitHubMannequinOrderFieldTest() {
        super(
                GitHubMannequinOrderField.class,
                GitHubMannequinOrderField::of,
                GitHubMannequinOrderField::value,
                "unknown-value");
    }
}
