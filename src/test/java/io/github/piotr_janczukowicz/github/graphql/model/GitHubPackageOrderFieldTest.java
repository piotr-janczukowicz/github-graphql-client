package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPackageOrderFieldTest extends AbstractClosedStringEnumTest<GitHubPackageOrderField> {

    GitHubPackageOrderFieldTest() {
        super(
                GitHubPackageOrderField.class,
                GitHubPackageOrderField::of,
                GitHubPackageOrderField::value,
                "unknown-value");
    }
}
