package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSponsorsTierOrderFieldTest extends AbstractClosedStringEnumTest<GitHubSponsorsTierOrderField> {

    GitHubSponsorsTierOrderFieldTest() {
        super(
                GitHubSponsorsTierOrderField.class,
                GitHubSponsorsTierOrderField::of,
                GitHubSponsorsTierOrderField::value,
                "unknown-value");
    }
}
