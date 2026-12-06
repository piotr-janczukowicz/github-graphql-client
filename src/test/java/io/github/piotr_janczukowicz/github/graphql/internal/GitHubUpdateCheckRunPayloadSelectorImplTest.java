package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckRunSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateCheckRunPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"checkRun\":{\"completedAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"clientMutationId\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubUpdateCheckRunPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.checkRun(GitHubCheckRunSelector::completedAt));
        values.add(selector.clientMutationId());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubUpdateCheckRunPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubUpdateCheckRunPayloadSelectorImpl::new,
                GitHubUpdateCheckRunPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"), "x");
    }
}
