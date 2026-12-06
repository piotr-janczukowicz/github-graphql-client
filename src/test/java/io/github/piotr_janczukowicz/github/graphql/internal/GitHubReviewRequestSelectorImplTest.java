package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBotSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubReviewRequestSelectorImplTest {

    private static final String RESPONSE = "{" + "\"asCodeOwner\":true" + "," + "\"databaseId\":1" + ","
            + "\"id\":\"x\"" + "," + "\"pullRequest\":{\"activeLockReason\": \"OFF_TOPIC\"}" + ","
            + "\"requestedReviewer\":{\"__typename\": \"Bot\", \"avatarUrl\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitHubReviewRequestSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.asCodeOwner());
        values.add(selector.databaseId());
        values.add(selector.id());
        values.add(selector.pullRequest(GitHubPullRequestSelector::activeLockReason));
        values.add(
                selector.requestedReviewer(child -> child.on(GitHubBotSelector.class, GitHubBotSelector::avatarUrl)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubReviewRequestSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubReviewRequestSelectorImpl::new, GitHubReviewRequestSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, 1, "x", GitHubLockReason.OFF_TOPIC, "x");
    }
}
