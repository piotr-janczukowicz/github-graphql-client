package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUserBlockDurationTest extends AbstractOpenStringEnumTest<GitHubUserBlockDuration> {

    GitHubUserBlockDurationTest() {
        super(
                GitHubUserBlockDuration.class,
                GitHubUserBlockDuration::of,
                GitHubUserBlockDuration::value,
                "unknown-value",
                GitHubUserBlockDuration.UNRECOGNIZED);
    }
}
