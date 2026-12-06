package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2SortByFieldSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2SortBySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewGroupByFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewGroupByFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewLayout;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewVerticalGroupByFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewVerticalGroupByFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewVisibleFieldsFilterBuilder;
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
class GitHubProjectV2ViewSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{"
            + "\"configuration\":{\"visibleFields\": {\"nodes\": [{\"__typename\": \"ProjectV2Field\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}"
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"databaseId\":1" + ","
            + "\"fields\":{\"nodes\": [{\"__typename\": \"ProjectV2Field\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"filter\":\"x\"" + "," + "\"fullDatabaseId\":\"1\"" + ","
            + "\"groupBy\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"groupByFields\":{\"nodes\": [{\"__typename\": \"ProjectV2Field\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"layout\":\"BOARD_LAYOUT\"" + "," + "\"name\":\"x\"" + "," + "\"number\":1"
            + "," + "\"project\":{\"closed\": true}" + ","
            + "\"sortBy\":{\"nodes\": [{\"direction\": \"ASC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"sortByFields\":{\"nodes\": [{\"direction\": \"ASC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"verticalGroupBy\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"verticalGroupByFields\":{\"nodes\": [{\"__typename\": \"ProjectV2Field\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"visibleFields\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitHubProjectV2ViewSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.configuration(child -> child.visibleFields(
                Paging.first(1),
                child1 -> child1.on(GitHubProjectV2FieldSelector.class, GitHubProjectV2FieldSelector::createdAt))));
        values.add(selector.createdAt());
        values.add(selector.databaseId());
        values.add(selector.fields(
                Paging.first(1),
                GitHubProjectV2ViewFieldsFilterBuilder.builder()
                        .orderBy(GitHubProjectV2FieldOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubProjectV2FieldOrderField.CREATED_AT)
                                .build())
                        .build(),
                child -> child.on(GitHubProjectV2FieldSelector.class, GitHubProjectV2FieldSelector::createdAt)));
        values.add(selector.filter());
        values.add(selector.fullDatabaseId());
        values.add(selector.groupBy(
                Paging.first(1),
                GitHubProjectV2ViewGroupByFilterBuilder.builder()
                        .orderBy(GitHubProjectV2FieldOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubProjectV2FieldOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubProjectV2FieldSelector::createdAt));
        values.add(selector.groupByFields(
                Paging.first(1),
                GitHubProjectV2ViewGroupByFieldsFilterBuilder.builder()
                        .orderBy(GitHubProjectV2FieldOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubProjectV2FieldOrderField.CREATED_AT)
                                .build())
                        .build(),
                child -> child.on(GitHubProjectV2FieldSelector.class, GitHubProjectV2FieldSelector::createdAt)));
        values.add(selector.id());
        values.add(selector.layout());
        values.add(selector.name());
        values.add(selector.number());
        values.add(selector.project(GitHubProjectV2Selector::closed));
        values.add(selector.sortBy(Paging.first(1), GitHubProjectV2SortBySelector::direction));
        values.add(selector.sortByFields(Paging.first(1), GitHubProjectV2SortByFieldSelector::direction));
        values.add(selector.updatedAt());
        values.add(selector.verticalGroupBy(
                Paging.first(1),
                GitHubProjectV2ViewVerticalGroupByFilterBuilder.builder()
                        .orderBy(GitHubProjectV2FieldOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubProjectV2FieldOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubProjectV2FieldSelector::createdAt));
        values.add(selector.verticalGroupByFields(
                Paging.first(1),
                GitHubProjectV2ViewVerticalGroupByFieldsFilterBuilder.builder()
                        .orderBy(GitHubProjectV2FieldOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubProjectV2FieldOrderField.CREATED_AT)
                                .build())
                        .build(),
                child -> child.on(GitHubProjectV2FieldSelector.class, GitHubProjectV2FieldSelector::createdAt)));
        values.add(selector.visibleFields(
                Paging.first(1),
                GitHubProjectV2ViewVisibleFieldsFilterBuilder.builder()
                        .orderBy(GitHubProjectV2FieldOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubProjectV2FieldOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubProjectV2FieldSelector::createdAt));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubProjectV2ViewSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.fields(
                Paging.first(1),
                child -> child.on(GitHubProjectV2FieldSelector.class, GitHubProjectV2FieldSelector::createdAt)));
        values.add(selector.groupBy(Paging.first(1), GitHubProjectV2FieldSelector::createdAt));
        values.add(selector.groupByFields(
                Paging.first(1),
                child -> child.on(GitHubProjectV2FieldSelector.class, GitHubProjectV2FieldSelector::createdAt)));
        values.add(selector.verticalGroupBy(Paging.first(1), GitHubProjectV2FieldSelector::createdAt));
        values.add(selector.verticalGroupByFields(
                Paging.first(1),
                child -> child.on(GitHubProjectV2FieldSelector.class, GitHubProjectV2FieldSelector::createdAt)));
        values.add(selector.visibleFields(Paging.first(1), GitHubProjectV2FieldSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubProjectV2ViewSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubProjectV2ViewSelectorImpl::new, GitHubProjectV2ViewSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        BigInteger.ONE,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        GitHubProjectV2ViewLayout.BOARD_LAYOUT,
                        "x",
                        1,
                        true,
                        new Connection<>(List.of(GitHubOrderDirection.ASC), false, null),
                        new Connection<>(List.of(GitHubOrderDirection.ASC), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubProjectV2ViewSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubProjectV2ViewSelectorImpl::new,
                GitHubProjectV2ViewSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
