package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationOrderFieldTest extends AbstractClosedStringEnumTest<GitHubOrganizationOrderField> {

    GitHubOrganizationOrderFieldTest() {
        super(
                GitHubOrganizationOrderField.class,
                GitHubOrganizationOrderField::of,
                GitHubOrganizationOrderField::value,
                "unknown-value");
    }
}
