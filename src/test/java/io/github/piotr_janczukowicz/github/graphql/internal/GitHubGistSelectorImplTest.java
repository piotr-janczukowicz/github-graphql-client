package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistFileSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistFilesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistForksFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistStargazersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGistSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{"
            + "\"comments\":{\"nodes\": [{\"authorAssociation\": \"COLLABORATOR\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"description\":\"x\"" + ","
            + "\"files\":[{\"encodedName\": \"x\"}]" + ","
            + "\"forks\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"isFork\":true" + "," + "\"isPublic\":true" + "," + "\"name\":\"x\"" + ","
            + "\"owner\":{\"avatarUrl\": \"x\"}" + "," + "\"pushedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"resourcePath\":\"x\"" + "," + "\"stargazerCount\":1" + ","
            + "\"stargazers\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\"" + "," + "\"viewerHasStarred\":true"
            + "}";

    private static List<Object> readWithArguments(final GitHubGistSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.comments(Paging.first(1), GitHubGistCommentSelector::authorAssociation));
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.files(
                GitHubGistFilesFilterBuilder.builder().limit(1).oid("x").build(), GitHubGistFileSelector::encodedName));
        values.add(selector.forks(
                Paging.first(1),
                GitHubGistForksFilterBuilder.builder()
                        .orderBy(GitHubGistOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubGistOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubGistSelector::createdAt));
        values.add(selector.id());
        values.add(selector.isFork());
        values.add(selector.isPublic());
        values.add(selector.name());
        values.add(selector.owner(GitHubRepositoryOwnerSelector::avatarUrl));
        values.add(selector.pushedAt());
        values.add(selector.resourcePath());
        values.add(selector.stargazerCount());
        values.add(selector.stargazers(
                Paging.first(1),
                GitHubGistStargazersFilterBuilder.builder()
                        .orderBy(GitHubStarOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubStarOrderField.STARRED_AT)
                                .build())
                        .build(),
                GitHubUserSelector::anyPinnableItems));
        values.add(selector.updatedAt());
        values.add(selector.url());
        values.add(selector.viewerHasStarred());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubGistSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.files(GitHubGistFileSelector::encodedName));
        values.add(selector.forks(Paging.first(1), GitHubGistSelector::createdAt));
        values.add(selector.stargazers(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubGistSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubGistSelectorImpl::new, GitHubGistSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        List.of("x"),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        true,
                        true,
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        1,
                        new Connection<>(List.of(true), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubGistSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubGistSelectorImpl::new, GitHubGistSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null));
    }
}
