package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionContent;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionGroupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseAssetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseReactionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseReleaseAssetsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseShortDescriptionHTMLFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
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
class GitHubReleaseSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"author\":{\"anyPinnableItems\": true}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"databaseId\":1" + "," + "\"description\":\"x\"" + ","
            + "\"descriptionHTML\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"immutable\":true" + "," + "\"isDraft\":true"
            + "," + "\"isLatest\":true" + "," + "\"isPrerelease\":true" + ","
            + "\"mentions\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"name\":\"x\"" + "," + "\"publishedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"reactionGroups\":[{\"content\": \"CONFUSED\"}]" + ","
            + "\"reactions\":{\"nodes\": [{\"content\": \"CONFUSED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"releaseAssets\":{\"nodes\": [{\"contentType\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repository\":{\"allowUpdateBranch\": true}" + "," + "\"resourcePath\":\"x\"" + ","
            + "\"shortDescriptionHTML\":\"x\"" + "," + "\"tag\":{\"id\": \"x\"}" + ","
            + "\"tagCommit\":{\"abbreviatedOid\": \"x\"}" + "," + "\"tagName\":\"x\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\"" + "," + "\"viewerCanReact\":true" + "}";

    private static List<Object> readWithArguments(final GitHubReleaseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.author(GitHubUserSelector::anyPinnableItems));
        values.add(selector.createdAt());
        values.add(selector.databaseId());
        values.add(selector.description());
        values.add(selector.descriptionHTML());
        values.add(selector.id());
        values.add(selector.immutable());
        values.add(selector.isDraft());
        values.add(selector.isLatest());
        values.add(selector.isPrerelease());
        values.add(selector.mentions(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.name());
        values.add(selector.publishedAt());
        values.add(selector.reactionGroups(GitHubReactionGroupSelector::content));
        values.add(selector.reactions(
                Paging.first(1),
                GitHubReleaseReactionsFilterBuilder.builder()
                        .content(GitHubReactionContent.CONFUSED)
                        .orderBy(GitHubReactionOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubReactionOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubReactionSelector::content));
        values.add(selector.releaseAssets(
                Paging.first(1),
                GitHubReleaseReleaseAssetsFilterBuilder.builder().name("x").build(),
                GitHubReleaseAssetSelector::contentType));
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.resourcePath());
        values.add(selector.shortDescriptionHTML(GitHubReleaseShortDescriptionHTMLFilterBuilder.builder()
                .limit(1)
                .build()));
        values.add(selector.tag(GitHubRefSelector::id));
        values.add(selector.tagCommit(GitHubCommitSelector::abbreviatedOid));
        values.add(selector.tagName());
        values.add(selector.updatedAt());
        values.add(selector.url());
        values.add(selector.viewerCanReact());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubReleaseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.reactions(Paging.first(1), GitHubReactionSelector::content));
        values.add(selector.releaseAssets(Paging.first(1), GitHubReleaseAssetSelector::contentType));
        values.add(selector.shortDescriptionHTML());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubReleaseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubReleaseSelectorImpl::new, GitHubReleaseSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        "x",
                        "x",
                        "x",
                        true,
                        true,
                        true,
                        true,
                        new Connection<>(List.of(true), false, null),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        List.of(GitHubReactionContent.CONFUSED),
                        new Connection<>(List.of(GitHubReactionContent.CONFUSED), false, null),
                        new Connection<>(List.of("x"), false, null),
                        true,
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubReleaseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubReleaseSelectorImpl::new, GitHubReleaseSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(GitHubReactionContent.CONFUSED), false, null),
                        new Connection<>(List.of("x"), false, null),
                        "x");
    }
}
