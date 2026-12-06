package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldDateSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueFieldDateValueSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"field\":{\"__typename\": \"IssueFieldDate\", \"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
                    + "\"id\":\"x\"" + "," + "\"value\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubIssueFieldDateValueSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.field(
                child -> child.on(GitHubIssueFieldDateSelector.class, GitHubIssueFieldDateSelector::createdAt)));
        values.add(selector.id());
        values.add(selector.value());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubIssueFieldDateValueSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubIssueFieldDateValueSelectorImpl::new,
                GitHubIssueFieldDateValueSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"), "x", "x");
    }
}
