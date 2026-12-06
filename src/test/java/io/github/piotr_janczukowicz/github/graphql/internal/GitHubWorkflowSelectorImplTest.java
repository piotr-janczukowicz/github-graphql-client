package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowRunOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowRunOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowRunSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowRunsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowState;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWorkflowSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"databaseId\":1"
            + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"resourcePath\":\"x\"" + ","
            + "\"runs\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"state\":\"ACTIVE\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\""
            + "}";

    private static List<Object> readWithArguments(final GitHubWorkflowSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.databaseId());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.resourcePath());
        values.add(selector.runs(
                Paging.first(1),
                GitHubWorkflowRunsFilterBuilder.builder()
                        .orderBy(GitHubWorkflowRunOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubWorkflowRunOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubWorkflowRunSelector::createdAt));
        values.add(selector.state());
        values.add(selector.updatedAt());
        values.add(selector.url());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubWorkflowSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.runs(Paging.first(1), GitHubWorkflowRunSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubWorkflowSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubWorkflowSelectorImpl::new, GitHubWorkflowSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        GitHubWorkflowState.ACTIVE,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubWorkflowSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubWorkflowSelectorImpl::new, GitHubWorkflowSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
