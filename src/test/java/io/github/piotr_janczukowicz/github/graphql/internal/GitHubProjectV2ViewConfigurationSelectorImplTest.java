package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProjectV2ViewConfigurationSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"visibleFields\":{\"nodes\": [{\"__typename\": \"ProjectV2Field\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitHubProjectV2ViewConfigurationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.visibleFields(
                Paging.first(1),
                child -> child.on(GitHubProjectV2FieldSelector.class, GitHubProjectV2FieldSelector::createdAt)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubProjectV2ViewConfigurationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubProjectV2ViewConfigurationSelectorImpl::new,
                GitHubProjectV2ViewConfigurationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null));
    }
}
