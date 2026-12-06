package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPackageVersionOrderFieldTest extends AbstractClosedStringEnumTest<GitHubPackageVersionOrderField> {

    GitHubPackageVersionOrderFieldTest() {
        super(
                GitHubPackageVersionOrderField.class,
                GitHubPackageVersionOrderField::of,
                GitHubPackageVersionOrderField::value,
                "unknown-value");
    }
}
