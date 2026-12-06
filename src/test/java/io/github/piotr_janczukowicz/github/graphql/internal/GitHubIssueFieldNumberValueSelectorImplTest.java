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
class GitHubIssueFieldNumberValueSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"field\":{\"__typename\": \"IssueFieldDate\", \"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
                    + "\"id\":\"x\"" + "," + "\"value\":1.5" + "}";

    private static List<Object> readWithArguments(final GitHubIssueFieldNumberValueSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.field(
                child -> child.on(GitHubIssueFieldDateSelector.class, GitHubIssueFieldDateSelector::createdAt)));
        values.add(selector.id());
        values.add(selector.value());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubIssueFieldNumberValueSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubIssueFieldNumberValueSelectorImpl::new,
                GitHubIssueFieldNumberValueSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"), "x", 1.5);
    }
}
