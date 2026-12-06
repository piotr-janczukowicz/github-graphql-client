package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldDateSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldSingleSelectOptionColor;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldSingleSelectOptionSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueFieldMultiSelectValueSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"field\":{\"__typename\": \"IssueFieldDate\", \"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
                    + "\"id\":\"x\"" + "," + "\"options\":[{\"color\": \"BLUE\"}]" + "," + "\"value\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubIssueFieldMultiSelectValueSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.field(
                child -> child.on(GitHubIssueFieldDateSelector.class, GitHubIssueFieldDateSelector::createdAt)));
        values.add(selector.id());
        values.add(selector.options(GitHubIssueFieldSingleSelectOptionSelector::color));
        values.add(selector.value());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubIssueFieldMultiSelectValueSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubIssueFieldMultiSelectValueSelectorImpl::new,
                GitHubIssueFieldMultiSelectValueSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        List.of(GitHubIssueFieldSingleSelectOptionColor.BLUE),
                        "x");
    }
}
