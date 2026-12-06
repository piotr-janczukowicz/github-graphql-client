package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubDeleteProjectCardPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"column\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"deletedCardId\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubDeleteProjectCardPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.column(GitHubProjectColumnSelector::createdAt));
        values.add(selector.deletedCardId());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubDeleteProjectCardPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubDeleteProjectCardPayloadSelectorImpl::new,
                GitHubDeleteProjectCardPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", Instant.parse("2024-05-01T10:15:30Z"), "x");
    }
}
