package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubDefaultRepositoryPermissionFieldTest
        extends AbstractClosedStringEnumTest<GitHubDefaultRepositoryPermissionField> {

    GitHubDefaultRepositoryPermissionFieldTest() {
        super(
                GitHubDefaultRepositoryPermissionField.class,
                GitHubDefaultRepositoryPermissionField::of,
                GitHubDefaultRepositoryPermissionField::value,
                "unknown-value");
    }
}
