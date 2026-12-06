package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubReleaseOrderFieldTest extends AbstractClosedStringEnumTest<GitHubReleaseOrderField> {

    GitHubReleaseOrderFieldTest() {
        super(
                GitHubReleaseOrderField.class,
                GitHubReleaseOrderField::of,
                GitHubReleaseOrderField::value,
                "unknown-value");
    }
}
