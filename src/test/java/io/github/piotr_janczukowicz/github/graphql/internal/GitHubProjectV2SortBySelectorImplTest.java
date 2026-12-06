package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProjectV2SortBySelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"direction\":\"ASC\"" + "," + "\"field\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "}";

    private static List<Object> readWithArguments(final GitHubProjectV2SortBySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.direction());
        values.add(selector.field(GitHubProjectV2FieldSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubProjectV2SortBySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubProjectV2SortBySelectorImpl::new,
                GitHubProjectV2SortBySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitHubOrderDirection.ASC, Instant.parse("2024-05-01T10:15:30Z"));
    }
}
