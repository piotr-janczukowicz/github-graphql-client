package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewRequestReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReviewRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRequestCopilotCodeReviewPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"actor\":{\"avatarUrl\": \"x\"}" + "," + "\"clientMutationId\":\"x\""
            + "," + "\"failureReason\":\"ACTOR_INELIGIBLE\"" + ","
            + "\"pullRequest\":{\"activeLockReason\": \"OFF_TOPIC\"}" + ","
            + "\"reviewRequest\":{\"asCodeOwner\": true}" + "," + "\"success\":true" + "}";

    private static List<Object> readWithArguments(final GitHubRequestCopilotCodeReviewPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actor(GitHubActorSelector::avatarUrl));
        values.add(selector.clientMutationId());
        values.add(selector.failureReason());
        values.add(selector.pullRequest(GitHubPullRequestSelector::activeLockReason));
        values.add(selector.reviewRequest(GitHubReviewRequestSelector::asCodeOwner));
        values.add(selector.success());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRequestCopilotCodeReviewPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRequestCopilotCodeReviewPayloadSelectorImpl::new,
                GitHubRequestCopilotCodeReviewPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        GitHubCopilotCodeReviewRequestReason.ACTOR_INELIGIBLE,
                        GitHubLockReason.OFF_TOPIC,
                        true,
                        true);
    }
}
