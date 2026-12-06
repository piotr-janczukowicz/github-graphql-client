package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldSelector;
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
class GitHubProjectV2ItemFieldUserValueSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"field\":{\"__typename\": \"ProjectV2Field\", \"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
                    + "\"users\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "}";

    private static List<Object> readWithArguments(final GitHubProjectV2ItemFieldUserValueSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.field(
                child -> child.on(GitHubProjectV2FieldSelector.class, GitHubProjectV2FieldSelector::createdAt)));
        values.add(selector.users(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubProjectV2ItemFieldUserValueSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubProjectV2ItemFieldUserValueSelectorImpl::new,
                GitHubProjectV2ItemFieldUserValueSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(Instant.parse("2024-05-01T10:15:30Z"), new Connection<>(List.of(true), false, null));
    }
}
