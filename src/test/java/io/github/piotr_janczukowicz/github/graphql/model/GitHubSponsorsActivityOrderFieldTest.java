package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSponsorsActivityOrderFieldTest extends AbstractClosedStringEnumTest<GitHubSponsorsActivityOrderField> {

    GitHubSponsorsActivityOrderFieldTest() {
        super(
                GitHubSponsorsActivityOrderField.class,
                GitHubSponsorsActivityOrderField::of,
                GitHubSponsorsActivityOrderField::value,
                "unknown-value");
    }
}
