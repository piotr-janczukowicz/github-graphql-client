package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSponsorableOrderFieldTest extends AbstractClosedStringEnumTest<GitHubSponsorableOrderField> {

    GitHubSponsorableOrderFieldTest() {
        super(
                GitHubSponsorableOrderField.class,
                GitHubSponsorableOrderField::of,
                GitHubSponsorableOrderField::value,
                "unknown-value");
    }
}
