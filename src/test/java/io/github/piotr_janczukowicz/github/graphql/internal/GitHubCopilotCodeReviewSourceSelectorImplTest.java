package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewSourceKind;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewSourceScope;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCopilotCodeReviewSourceSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"contributorId\":\"x\"" + "," + "\"kind\":\"CUSTOM_AGENT\"" + "," + "\"name\":\"x\"" + ","
                    + "\"path\":\"x\"" + "," + "\"pluginName\":\"x\"" + "," + "\"scope\":\"ENTERPRISE\"" + "}";

    private static List<Object> readWithArguments(final GitHubCopilotCodeReviewSourceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.contributorId());
        values.add(selector.kind());
        values.add(selector.name());
        values.add(selector.path());
        values.add(selector.pluginName());
        values.add(selector.scope());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCopilotCodeReviewSourceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubCopilotCodeReviewSourceSelectorImpl::new,
                GitHubCopilotCodeReviewSourceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        GitHubCopilotCodeReviewSourceKind.CUSTOM_AGENT,
                        "x",
                        "x",
                        "x",
                        GitHubCopilotCodeReviewSourceScope.ENTERPRISE);
    }
}
