package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSponsorsGoalKindTest extends AbstractOpenStringEnumTest<GitHubSponsorsGoalKind> {

    GitHubSponsorsGoalKindTest() {
        super(
                GitHubSponsorsGoalKind.class,
                GitHubSponsorsGoalKind::of,
                GitHubSponsorsGoalKind::value,
                "unknown-value",
                GitHubSponsorsGoalKind.UNRECOGNIZED);
    }
}
