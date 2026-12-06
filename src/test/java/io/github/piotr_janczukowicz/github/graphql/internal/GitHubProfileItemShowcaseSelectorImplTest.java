package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProfileItemShowcaseSelectorImplTest {

    private static final String RESPONSE = "{" + "\"hasPinnedItems\":true" + ","
            + "\"items\":{\"nodes\": [{\"__typename\": \"Gist\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitHubProfileItemShowcaseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.hasPinnedItems());
        values.add(selector.items(
                Paging.first(1), child -> child.on(GitHubGistSelector.class, GitHubGistSelector::createdAt)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubProfileItemShowcaseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubProfileItemShowcaseSelectorImpl::new,
                GitHubProfileItemShowcaseSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(true, new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null));
    }
}
