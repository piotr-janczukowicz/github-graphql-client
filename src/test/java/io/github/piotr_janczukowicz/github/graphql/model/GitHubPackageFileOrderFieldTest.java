package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPackageFileOrderFieldTest extends AbstractClosedStringEnumTest<GitHubPackageFileOrderField> {

    GitHubPackageFileOrderFieldTest() {
        super(
                GitHubPackageFileOrderField.class,
                GitHubPackageFileOrderField::of,
                GitHubPackageFileOrderField::value,
                "unknown-value");
    }
}
