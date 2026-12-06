package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDraftIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldDateValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldValueOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldValueOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldValuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubProjectV2ItemSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"content\":{\"__typename\": \"DraftIssue\", \"body\": \"x\"}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"creator\":{\"avatarUrl\": \"x\"}" + ","
            + "\"databaseId\":1" + ","
            + "\"fieldValueByName\":{\"__typename\": \"ProjectV2ItemFieldDateValue\", \"createdAt\": \"2024-05-01T10:15:30Z\"}"
            + ","
            + "\"fieldValues\":{\"nodes\": [{\"__typename\": \"ProjectV2ItemFieldDateValue\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"fullDatabaseId\":\"1\"" + "," + "\"id\":\"x\"" + "," + "\"isArchived\":true" + ","
            + "\"project\":{\"closed\": true}" + "," + "\"type\":\"DRAFT_ISSUE\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitHubProjectV2ItemSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.content(child -> child.on(GitHubDraftIssueSelector.class, GitHubDraftIssueSelector::body)));
        values.add(selector.createdAt());
        values.add(selector.creator(GitHubActorSelector::avatarUrl));
        values.add(selector.databaseId());
        values.add(selector.fieldValueByName(
                "x",
                child -> child.on(
                        GitHubProjectV2ItemFieldDateValueSelector.class,
                        GitHubProjectV2ItemFieldDateValueSelector::createdAt)));
        values.add(selector.fieldValues(
                Paging.first(1),
                GitHubProjectV2ItemFieldValuesFilterBuilder.builder()
                        .orderBy(GitHubProjectV2ItemFieldValueOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubProjectV2ItemFieldValueOrderField.POSITION)
                                .build())
                        .build(),
                child -> child.on(
                        GitHubProjectV2ItemFieldDateValueSelector.class,
                        GitHubProjectV2ItemFieldDateValueSelector::createdAt)));
        values.add(selector.fullDatabaseId());
        values.add(selector.id());
        values.add(selector.isArchived());
        values.add(selector.project(GitHubProjectV2Selector::closed));
        values.add(selector.type());
        values.add(selector.updatedAt());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubProjectV2ItemSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.fieldValues(
                Paging.first(1),
                child -> child.on(
                        GitHubProjectV2ItemFieldDateValueSelector.class,
                        GitHubProjectV2ItemFieldDateValueSelector::createdAt)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubProjectV2ItemSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubProjectV2ItemSelectorImpl::new, GitHubProjectV2ItemSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        BigInteger.ONE,
                        "x",
                        true,
                        true,
                        GitHubProjectV2ItemType.DRAFT_ISSUE,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubProjectV2ItemSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubProjectV2ItemSelectorImpl::new,
                GitHubProjectV2ItemSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
