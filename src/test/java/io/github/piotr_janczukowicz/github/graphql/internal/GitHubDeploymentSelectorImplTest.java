package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeploymentSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"commit\":{\"abbreviatedOid\": \"x\"}" + "," + "\"commitOid\":\"x\""
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"creator\":{\"avatarUrl\": \"x\"}" + ","
            + "\"databaseId\":1" + "," + "\"description\":\"x\"" + "," + "\"environment\":\"x\"" + "," + "\"id\":\"x\""
            + "," + "\"latestEnvironment\":\"x\"" + "," + "\"latestStatus\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}"
            + "," + "\"originalEnvironment\":\"x\"" + "," + "\"payload\":\"x\"" + "," + "\"ref\":{\"id\": \"x\"}" + ","
            + "\"repository\":{\"allowUpdateBranch\": true}" + "," + "\"state\":\"ABANDONED\"" + ","
            + "\"statuses\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"task\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitHubDeploymentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.commit(GitHubCommitSelector::abbreviatedOid));
        values.add(selector.commitOid());
        values.add(selector.createdAt());
        values.add(selector.creator(GitHubActorSelector::avatarUrl));
        values.add(selector.databaseId());
        values.add(selector.description());
        values.add(selector.environment());
        values.add(selector.id());
        values.add(selector.latestEnvironment());
        values.add(selector.latestStatus(GitHubDeploymentStatusSelector::createdAt));
        values.add(selector.originalEnvironment());
        values.add(selector.payload());
        values.add(selector.ref(GitHubRefSelector::id));
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.state());
        values.add(selector.statuses(Paging.first(1), GitHubDeploymentStatusSelector::createdAt));
        values.add(selector.task());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubDeploymentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubDeploymentSelectorImpl::new, GitHubDeploymentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        1,
                        "x",
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        "x",
                        true,
                        GitHubDeploymentState.ABANDONED,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }
}
