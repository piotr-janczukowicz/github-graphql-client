package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSponsorOrderFieldTest extends AbstractClosedStringEnumTest<GitHubSponsorOrderField> {

    GitHubSponsorOrderFieldTest() {
        super(
                GitHubSponsorOrderField.class,
                GitHubSponsorOrderField::of,
                GitHubSponsorOrderField::value,
                "unknown-value");
    }
}
