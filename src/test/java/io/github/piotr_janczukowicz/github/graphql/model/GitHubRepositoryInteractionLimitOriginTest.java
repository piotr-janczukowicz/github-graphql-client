package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryInteractionLimitOriginTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryInteractionLimitOrigin> {

    GitHubRepositoryInteractionLimitOriginTest() {
        super(
                GitHubRepositoryInteractionLimitOrigin.class,
                GitHubRepositoryInteractionLimitOrigin::of,
                GitHubRepositoryInteractionLimitOrigin::value,
                "unknown-value",
                GitHubRepositoryInteractionLimitOrigin.UNRECOGNIZED);
    }
}
