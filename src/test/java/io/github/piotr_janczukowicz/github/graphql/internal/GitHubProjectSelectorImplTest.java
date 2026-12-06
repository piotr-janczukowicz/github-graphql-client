package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardArchivedState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectPendingCardsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectProgressSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectState;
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
class GitHubProjectSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"body\":\"x\"" + "," + "\"bodyHTML\":\"x\"" + "," + "\"closed\":true"
            + "," + "\"closedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"columns\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"creator\":{\"avatarUrl\": \"x\"}" + ","
            + "\"databaseId\":1" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"number\":1" + ","
            + "\"owner\":{\"id\": \"x\"}" + ","
            + "\"pendingCards\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"progress\":{\"doneCount\": 1}" + "," + "\"resourcePath\":\"x\"" + "," + "\"state\":\"CLOSED\""
            + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\"" + "," + "\"viewerCanClose\":true"
            + "," + "\"viewerCanReopen\":true" + "," + "\"viewerCanUpdate\":true" + "}";

    private static List<Object> readWithArguments(final GitHubProjectSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.body());
        values.add(selector.bodyHTML());
        values.add(selector.closed());
        values.add(selector.closedAt());
        values.add(selector.columns(Paging.first(1), GitHubProjectColumnSelector::createdAt));
        values.add(selector.createdAt());
        values.add(selector.creator(GitHubActorSelector::avatarUrl));
        values.add(selector.databaseId());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.number());
        values.add(selector.owner(GitHubProjectOwnerSelector::id));
        values.add(selector.pendingCards(
                Paging.first(1),
                GitHubProjectPendingCardsFilterBuilder.builder()
                        .archivedStates(List.of(GitHubProjectCardArchivedState.ARCHIVED))
                        .build(),
                GitHubProjectCardSelector::createdAt));
        values.add(selector.progress(GitHubProjectProgressSelector::doneCount));
        values.add(selector.resourcePath());
        values.add(selector.state());
        values.add(selector.updatedAt());
        values.add(selector.url());
        values.add(selector.viewerCanClose());
        values.add(selector.viewerCanReopen());
        values.add(selector.viewerCanUpdate());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubProjectSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.pendingCards(Paging.first(1), GitHubProjectCardSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubProjectSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubProjectSelectorImpl::new, GitHubProjectSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        1,
                        "x",
                        "x",
                        1,
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        "x",
                        GitHubProjectState.CLOSED,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        true,
                        true,
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubProjectSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubProjectSelectorImpl::new, GitHubProjectSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
