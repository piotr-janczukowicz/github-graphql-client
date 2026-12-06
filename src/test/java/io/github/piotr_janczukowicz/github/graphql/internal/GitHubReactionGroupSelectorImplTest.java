package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBotSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionContent;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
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
class GitHubReactionGroupSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"content\":\"CONFUSED\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"reactors\":{\"nodes\": [{\"__typename\": \"Bot\", \"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"subject\":{\"databaseId\": 1}" + ","
                    + "\"users\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"viewerHasReacted\":true" + "}";

    private static List<Object> readWithArguments(final GitHubReactionGroupSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.content());
        values.add(selector.createdAt());
        values.add(selector.reactors(
                Paging.first(1), child -> child.on(GitHubBotSelector.class, GitHubBotSelector::avatarUrl)));
        values.add(selector.subject(GitHubReactableSelector::databaseId));
        values.add(selector.users(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.viewerHasReacted());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubReactionGroupSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubReactionGroupSelectorImpl::new, GitHubReactionGroupSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitHubReactionContent.CONFUSED,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        new Connection<>(List.of("x"), false, null),
                        1,
                        new Connection<>(List.of(true), false, null),
                        true);
    }
}
