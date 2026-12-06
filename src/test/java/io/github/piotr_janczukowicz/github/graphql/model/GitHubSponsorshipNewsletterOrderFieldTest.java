package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSponsorshipNewsletterOrderFieldTest
        extends AbstractClosedStringEnumTest<GitHubSponsorshipNewsletterOrderField> {

    GitHubSponsorshipNewsletterOrderFieldTest() {
        super(
                GitHubSponsorshipNewsletterOrderField.class,
                GitHubSponsorshipNewsletterOrderField::of,
                GitHubSponsorshipNewsletterOrderField::value,
                "unknown-value");
    }
}
