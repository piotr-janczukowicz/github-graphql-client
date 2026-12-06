package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserEdgeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRequestReviewsByLoginPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"actor\":{\"avatarUrl\": \"x\"}" + "," + "\"clientMutationId\":\"x\""
            + "," + "\"pullRequest\":{\"activeLockReason\": \"OFF_TOPIC\"}" + ","
            + "\"requestedReviewersEdge\":{\"cursor\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitHubRequestReviewsByLoginPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actor(GitHubActorSelector::avatarUrl));
        values.add(selector.clientMutationId());
        values.add(selector.pullRequest(GitHubPullRequestSelector::activeLockReason));
        values.add(selector.requestedReviewersEdge(GitHubUserEdgeSelector::cursor));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRequestReviewsByLoginPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRequestReviewsByLoginPayloadSelectorImpl::new,
                GitHubRequestReviewsByLoginPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", GitHubLockReason.OFF_TOPIC, "x");
    }
}
