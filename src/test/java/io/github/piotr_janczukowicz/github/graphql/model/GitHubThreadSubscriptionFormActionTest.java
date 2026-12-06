package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubThreadSubscriptionFormActionTest extends AbstractOpenStringEnumTest<GitHubThreadSubscriptionFormAction> {

    GitHubThreadSubscriptionFormActionTest() {
        super(
                GitHubThreadSubscriptionFormAction.class,
                GitHubThreadSubscriptionFormAction::of,
                GitHubThreadSubscriptionFormAction::value,
                "unknown-value",
                GitHubThreadSubscriptionFormAction.UNRECOGNIZED);
    }
}
