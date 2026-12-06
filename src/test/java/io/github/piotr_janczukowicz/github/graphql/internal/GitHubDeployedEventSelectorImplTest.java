package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeployedEventSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"actor\":{\"avatarUrl\": \"x\"}" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"databaseId\":1" + "," + "\"deployment\":{\"commitOid\": \"x\"}" + "," + "\"id\":\"x\"" + ","
                    + "\"pullRequest\":{\"activeLockReason\": \"OFF_TOPIC\"}" + "," + "\"ref\":{\"id\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitHubDeployedEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actor(GitHubActorSelector::avatarUrl));
        values.add(selector.createdAt());
        values.add(selector.databaseId());
        values.add(selector.deployment(GitHubDeploymentSelector::commitOid));
        values.add(selector.id());
        values.add(selector.pullRequest(GitHubPullRequestSelector::activeLockReason));
        values.add(selector.ref(GitHubRefSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubDeployedEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubDeployedEventSelectorImpl::new, GitHubDeployedEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x", Instant.parse("2024-05-01T10:15:30Z"), 1, "x", "x", GitHubLockReason.OFF_TOPIC, "x");
    }
}
