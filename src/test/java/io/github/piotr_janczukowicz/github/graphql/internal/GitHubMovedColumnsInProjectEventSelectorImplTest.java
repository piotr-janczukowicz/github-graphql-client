package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubMovedColumnsInProjectEventSelectorImplTest {

    private static final String RESPONSE = "{" + "\"actor\":{\"avatarUrl\": \"x\"}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"databaseId\":1" + "," + "\"id\":\"x\"" + ","
            + "\"previousProjectColumnName\":\"x\"" + "," + "\"project\":{\"closed\": true}" + ","
            + "\"projectCard\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"projectColumnName\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubMovedColumnsInProjectEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actor(GitHubActorSelector::avatarUrl));
        values.add(selector.createdAt());
        values.add(selector.databaseId());
        values.add(selector.id());
        values.add(selector.previousProjectColumnName());
        values.add(selector.project(GitHubProjectSelector::closed));
        values.add(selector.projectCard(GitHubProjectCardSelector::createdAt));
        values.add(selector.projectColumnName());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubMovedColumnsInProjectEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubMovedColumnsInProjectEventSelectorImpl::new,
                GitHubMovedColumnsInProjectEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1,
                        "x",
                        "x",
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x");
    }
}
