package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSponsorAndLifetimeValueOrderFieldTest
        extends AbstractClosedStringEnumTest<GitHubSponsorAndLifetimeValueOrderField> {

    GitHubSponsorAndLifetimeValueOrderFieldTest() {
        super(
                GitHubSponsorAndLifetimeValueOrderField.class,
                GitHubSponsorAndLifetimeValueOrderField::of,
                GitHubSponsorAndLifetimeValueOrderField::value,
                "unknown-value");
    }
}
