package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemArchivedState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2OwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2RepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2StatusOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2StatusUpdateOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2StatusUpdateSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2StatusUpdatesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2TeamsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2WorkflowOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2WorkflowSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2WorkflowsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2WorkflowsOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamSelector;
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
class GitHubProjectV2SelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"closed\":true" + "," + "\"closedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"creator\":{\"avatarUrl\": \"x\"}" + ","
            + "\"databaseId\":1" + ","
            + "\"field\":{\"__typename\": \"ProjectV2Field\", \"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"fields\":{\"nodes\": [{\"__typename\": \"ProjectV2Field\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"fullDatabaseId\":\"1\"" + "," + "\"id\":\"x\"" + ","
            + "\"items\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"number\":1" + "," + "\"owner\":{\"id\": \"x\"}" + "," + "\"public\":true" + ","
            + "\"readme\":\"x\"" + ","
            + "\"repositories\":{\"nodes\": [{\"allowUpdateBranch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"resourcePath\":\"x\"" + "," + "\"shortDescription\":\"x\"" + ","
            + "\"statusUpdates\":{\"nodes\": [{\"body\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"teams\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"template\":true" + "," + "\"title\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"url\":\"x\"" + "," + "\"view\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"viewerCanClose\":true" + "," + "\"viewerCanReopen\":true" + "," + "\"viewerCanUpdate\":true" + ","
            + "\"views\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"workflow\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"workflows\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitHubProjectV2SelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.closed());
        values.add(selector.closedAt());
        values.add(selector.createdAt());
        values.add(selector.creator(GitHubActorSelector::avatarUrl));
        values.add(selector.databaseId());
        values.add(selector.field(
                "x", child -> child.on(GitHubProjectV2FieldSelector.class, GitHubProjectV2FieldSelector::createdAt)));
        values.add(selector.fields(
                Paging.first(1),
                GitHubProjectV2FieldsFilterBuilder.builder()
                        .orderBy(GitHubProjectV2FieldOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubProjectV2FieldOrderField.CREATED_AT)
                                .build())
                        .build(),
                child -> child.on(GitHubProjectV2FieldSelector.class, GitHubProjectV2FieldSelector::createdAt)));
        values.add(selector.fullDatabaseId());
        values.add(selector.id());
        values.add(selector.items(
                Paging.first(1),
                GitHubProjectV2ItemsFilterBuilder.builder()
                        .archivedStates(List.of(GitHubProjectV2ItemArchivedState.ARCHIVED))
                        .orderBy(GitHubProjectV2ItemOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubProjectV2ItemOrderField.POSITION)
                                .build())
                        .query("x")
                        .build(),
                GitHubProjectV2ItemSelector::createdAt));
        values.add(selector.number());
        values.add(selector.owner(GitHubProjectV2OwnerSelector::id));
        values.add(selector.isPublic());
        values.add(selector.readme());
        values.add(selector.repositories(
                Paging.first(1),
                GitHubProjectV2RepositoriesFilterBuilder.builder()
                        .orderBy(GitHubRepositoryOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubRepositoryOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.resourcePath());
        values.add(selector.shortDescription());
        values.add(selector.statusUpdates(
                Paging.first(1),
                GitHubProjectV2StatusUpdatesFilterBuilder.builder()
                        .orderBy(GitHubProjectV2StatusOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubProjectV2StatusUpdateOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubProjectV2StatusUpdateSelector::body));
        values.add(selector.teams(
                Paging.first(1),
                GitHubProjectV2TeamsFilterBuilder.builder()
                        .orderBy(GitHubTeamOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubTeamOrderField.NAME)
                                .build())
                        .build(),
                GitHubTeamSelector::avatarUrl));
        values.add(selector.template());
        values.add(selector.title());
        values.add(selector.updatedAt());
        values.add(selector.url());
        values.add(selector.view(1, GitHubProjectV2ViewSelector::createdAt));
        values.add(selector.viewerCanClose());
        values.add(selector.viewerCanReopen());
        values.add(selector.viewerCanUpdate());
        values.add(selector.views(
                Paging.first(1),
                GitHubProjectV2ViewsFilterBuilder.builder()
                        .orderBy(GitHubProjectV2ViewOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubProjectV2ViewOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubProjectV2ViewSelector::createdAt));
        values.add(selector.workflow(1, GitHubProjectV2WorkflowSelector::createdAt));
        values.add(selector.workflows(
                Paging.first(1),
                GitHubProjectV2WorkflowsFilterBuilder.builder()
                        .orderBy(GitHubProjectV2WorkflowOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubProjectV2WorkflowsOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubProjectV2WorkflowSelector::createdAt));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubProjectV2SelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.fields(
                Paging.first(1),
                child -> child.on(GitHubProjectV2FieldSelector.class, GitHubProjectV2FieldSelector::createdAt)));
        values.add(selector.items(Paging.first(1), GitHubProjectV2ItemSelector::createdAt));
        values.add(selector.repositories(Paging.first(1), GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.statusUpdates(Paging.first(1), GitHubProjectV2StatusUpdateSelector::body));
        values.add(selector.teams(Paging.first(1), GitHubTeamSelector::avatarUrl));
        values.add(selector.views(Paging.first(1), GitHubProjectV2ViewSelector::createdAt));
        values.add(selector.workflows(Paging.first(1), GitHubProjectV2WorkflowSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubProjectV2SelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubProjectV2SelectorImpl::new, GitHubProjectV2SelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        BigInteger.ONE,
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        "x",
                        true,
                        "x",
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        true,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        true,
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubProjectV2SelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubProjectV2SelectorImpl::new, GitHubProjectV2SelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
