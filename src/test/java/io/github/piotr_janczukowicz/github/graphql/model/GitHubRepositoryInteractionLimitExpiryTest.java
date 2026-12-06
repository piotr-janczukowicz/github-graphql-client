package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRepositoryInteractionLimitExpiryTest
        extends AbstractClosedStringEnumTest<GitHubRepositoryInteractionLimitExpiry> {

    GitHubRepositoryInteractionLimitExpiryTest() {
        super(
                GitHubRepositoryInteractionLimitExpiry.class,
                GitHubRepositoryInteractionLimitExpiry::of,
                GitHubRepositoryInteractionLimitExpiry::value,
                "unknown-value");
    }
}
