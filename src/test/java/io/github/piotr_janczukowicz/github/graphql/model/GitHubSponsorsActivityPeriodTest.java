package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSponsorsActivityPeriodTest extends AbstractClosedStringEnumTest<GitHubSponsorsActivityPeriod> {

    GitHubSponsorsActivityPeriodTest() {
        super(
                GitHubSponsorsActivityPeriod.class,
                GitHubSponsorsActivityPeriod::of,
                GitHubSponsorsActivityPeriod::value,
                "unknown-value");
    }
}
