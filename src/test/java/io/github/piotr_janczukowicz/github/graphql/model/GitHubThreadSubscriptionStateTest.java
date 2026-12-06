package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubThreadSubscriptionStateTest extends AbstractOpenStringEnumTest<GitHubThreadSubscriptionState> {

    GitHubThreadSubscriptionStateTest() {
        super(
                GitHubThreadSubscriptionState.class,
                GitHubThreadSubscriptionState::of,
                GitHubThreadSubscriptionState::value,
                "unknown-value",
                GitHubThreadSubscriptionState.UNRECOGNIZED);
    }
}
