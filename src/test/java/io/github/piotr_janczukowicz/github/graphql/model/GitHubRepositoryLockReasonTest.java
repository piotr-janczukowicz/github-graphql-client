package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryLockReasonTest extends AbstractOpenStringEnumTest<GitHubRepositoryLockReason> {

    GitHubRepositoryLockReasonTest() {
        super(
                GitHubRepositoryLockReason.class,
                GitHubRepositoryLockReason::of,
                GitHubRepositoryLockReason::value,
                "unknown-value",
                GitHubRepositoryLockReason.UNRECOGNIZED);
    }
}
