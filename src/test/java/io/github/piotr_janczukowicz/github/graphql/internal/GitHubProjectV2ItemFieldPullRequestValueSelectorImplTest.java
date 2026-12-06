package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldPullRequestValuePullRequestsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProjectV2ItemFieldPullRequestValueSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"field\":{\"__typename\": \"ProjectV2Field\", \"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
                    + "\"pullRequests\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "}";

    private static List<Object> readWithArguments(final GitHubProjectV2ItemFieldPullRequestValueSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.field(
                child -> child.on(GitHubProjectV2FieldSelector.class, GitHubProjectV2FieldSelector::createdAt)));
        values.add(selector.pullRequests(
                Paging.first(1),
                GitHubProjectV2ItemFieldPullRequestValuePullRequestsFilterBuilder.builder()
                        .orderBy(GitHubPullRequestOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubPullRequestOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubPullRequestSelector::activeLockReason));
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitHubProjectV2ItemFieldPullRequestValueSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.pullRequests(Paging.first(1), GitHubPullRequestSelector::activeLockReason));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubProjectV2ItemFieldPullRequestValueSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubProjectV2ItemFieldPullRequestValueSelectorImpl::new,
                GitHubProjectV2ItemFieldPullRequestValueSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubProjectV2ItemFieldPullRequestValueSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubProjectV2ItemFieldPullRequestValueSelectorImpl::new,
                GitHubProjectV2ItemFieldPullRequestValueSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null));
    }
}
