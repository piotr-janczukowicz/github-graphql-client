package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRepositoryOrderFieldTest extends AbstractClosedStringEnumTest<GitHubRepositoryOrderField> {

    GitHubRepositoryOrderFieldTest() {
        super(
                GitHubRepositoryOrderField.class,
                GitHubRepositoryOrderField::of,
                GitHubRepositoryOrderField::value,
                "unknown-value");
    }
}
