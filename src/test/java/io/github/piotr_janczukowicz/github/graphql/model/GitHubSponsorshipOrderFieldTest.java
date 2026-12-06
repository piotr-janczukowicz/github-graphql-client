package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSponsorshipOrderFieldTest extends AbstractClosedStringEnumTest<GitHubSponsorshipOrderField> {

    GitHubSponsorshipOrderFieldTest() {
        super(
                GitHubSponsorshipOrderField.class,
                GitHubSponsorshipOrderField::of,
                GitHubSponsorshipOrderField::value,
                "unknown-value");
    }
}
