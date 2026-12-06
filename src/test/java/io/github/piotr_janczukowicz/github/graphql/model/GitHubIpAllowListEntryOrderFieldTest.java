package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubIpAllowListEntryOrderFieldTest extends AbstractClosedStringEnumTest<GitHubIpAllowListEntryOrderField> {

    GitHubIpAllowListEntryOrderFieldTest() {
        super(
                GitHubIpAllowListEntryOrderField.class,
                GitHubIpAllowListEntryOrderField::of,
                GitHubIpAllowListEntryOrderField::value,
                "unknown-value");
    }
}
