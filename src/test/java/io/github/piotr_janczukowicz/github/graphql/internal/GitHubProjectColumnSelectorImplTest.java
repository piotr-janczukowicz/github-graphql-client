package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardArchivedState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnCardsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnPurpose;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectSelector;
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
class GitHubProjectColumnSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{"
            + "\"cards\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"databaseId\":1" + "," + "\"id\":\"x\"" + ","
            + "\"name\":\"x\"" + "," + "\"project\":{\"closed\": true}" + "," + "\"purpose\":\"DONE\"" + ","
            + "\"resourcePath\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubProjectColumnSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cards(
                Paging.first(1),
                GitHubProjectColumnCardsFilterBuilder.builder()
                        .archivedStates(List.of(GitHubProjectCardArchivedState.ARCHIVED))
                        .build(),
                GitHubProjectCardSelector::createdAt));
        values.add(selector.createdAt());
        values.add(selector.databaseId());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.project(GitHubProjectSelector::closed));
        values.add(selector.purpose());
        values.add(selector.resourcePath());
        values.add(selector.updatedAt());
        values.add(selector.url());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubProjectColumnSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cards(Paging.first(1), GitHubProjectCardSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubProjectColumnSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubProjectColumnSelectorImpl::new, GitHubProjectColumnSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        "x",
                        "x",
                        true,
                        GitHubProjectColumnPurpose.DONE,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubProjectColumnSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubProjectColumnSelectorImpl::new,
                GitHubProjectColumnSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
