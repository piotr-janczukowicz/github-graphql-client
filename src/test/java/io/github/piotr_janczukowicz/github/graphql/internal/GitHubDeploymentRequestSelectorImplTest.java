package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnvironmentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeploymentRequestSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"currentUserCanApprove\":true" + "," + "\"environment\":{\"databaseId\": 1}" + ","
                    + "\"reviewers\":{\"nodes\": [{\"__typename\": \"Team\", \"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"waitTimer\":1" + "," + "\"waitTimerStartedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitHubDeploymentRequestSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.currentUserCanApprove());
        values.add(selector.environment(GitHubEnvironmentSelector::databaseId));
        values.add(selector.reviewers(
                Paging.first(1), child -> child.on(GitHubTeamSelector.class, GitHubTeamSelector::avatarUrl)));
        values.add(selector.waitTimer());
        values.add(selector.waitTimerStartedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubDeploymentRequestSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubDeploymentRequestSelectorImpl::new,
                GitHubDeploymentRequestSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true, 1, new Connection<>(List.of("x"), false, null), 1, Instant.parse("2024-05-01T10:15:30Z"));
    }
}
