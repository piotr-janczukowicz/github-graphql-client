package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarrableStargazersFilterBuilder;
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
class GitHubStarrableSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"stargazerCount\":1" + ","
            + "\"stargazers\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"viewerHasStarred\":true" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"__typename\":\"Gist\"" + "}";

    private static List<Object> readWithArguments(final GitHubStarrableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.stargazerCount());
        values.add(selector.stargazers(
                Paging.first(1),
                GitHubStarrableStargazersFilterBuilder.builder()
                        .orderBy(GitHubStarOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubStarOrderField.STARRED_AT)
                                .build())
                        .build(),
                GitHubUserSelector::anyPinnableItems));
        values.add(selector.viewerHasStarred());
        values.add(selector.on(GitHubGistSelector.class, GitHubGistSelector::createdAt));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubStarrableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.stargazers(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubStarrableSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubStarrableSelectorImpl::new, GitHubStarrableSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        1,
                        new Connection<>(List.of(true), false, null),
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubStarrableSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubStarrableSelectorImpl::new, GitHubStarrableSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(true), false, null));
    }
}
