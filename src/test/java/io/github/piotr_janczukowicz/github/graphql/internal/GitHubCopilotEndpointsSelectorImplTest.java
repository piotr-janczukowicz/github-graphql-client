package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCopilotEndpointsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"api\":\"x\"" + "," + "\"exp\":\"x\"" + ","
            + "\"originTracker\":\"x\"" + "," + "\"proxy\":\"x\"" + "," + "\"telemetry\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubCopilotEndpointsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.api());
        values.add(selector.exp());
        values.add(selector.originTracker());
        values.add(selector.proxy());
        values.add(selector.telemetry());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCopilotEndpointsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubCopilotEndpointsSelectorImpl::new,
                GitHubCopilotEndpointsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x");
    }
}
