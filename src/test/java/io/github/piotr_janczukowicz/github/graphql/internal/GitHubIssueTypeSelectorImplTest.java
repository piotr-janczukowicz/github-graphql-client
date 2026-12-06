package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldDateSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFiltersBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeColor;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeIssuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubIssueTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"color\":\"BLUE\"" + "," + "\"description\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"isEnabled\":true" + "," + "\"isPrivate\":true" + ","
            + "\"issues\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"name\":\"x\"" + ","
            + "\"pinnedFields\":[{\"__typename\": \"IssueFieldDate\", \"createdAt\": \"2024-05-01T10:15:30Z\"}]" + "}";

    private static List<Object> readWithArguments(final GitHubIssueTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.color());
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.isEnabled());
        values.add(selector.isPrivate());
        values.add(selector.issues(
                "x",
                Paging.first(1),
                GitHubIssueTypeIssuesFilterBuilder.builder()
                        .filterBy(GitHubIssueFiltersBuilder.builder().build())
                        .labels(List.of("x"))
                        .orderBy(GitHubIssueOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIssueOrderField.COMMENTS)
                                .build())
                        .states(List.of(GitHubIssueState.CLOSED))
                        .build(),
                GitHubIssueSelector::activeLockReason));
        values.add(selector.name());
        values.add(selector.pinnedFields(
                child -> child.on(GitHubIssueFieldDateSelector.class, GitHubIssueFieldDateSelector::createdAt)));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubIssueTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.issues("x", Paging.first(1), GitHubIssueSelector::activeLockReason));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubIssueTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubIssueTypeSelectorImpl::new, GitHubIssueTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitHubIssueTypeColor.BLUE,
                        "x",
                        "x",
                        true,
                        true,
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        "x",
                        List.of(Instant.parse("2024-05-01T10:15:30Z")));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubIssueTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubIssueTypeSelectorImpl::new, GitHubIssueTypeSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null));
    }
}
