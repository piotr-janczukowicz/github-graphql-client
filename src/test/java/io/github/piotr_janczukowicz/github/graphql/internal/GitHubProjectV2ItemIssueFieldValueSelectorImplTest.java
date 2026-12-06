package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldDateValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProjectV2ItemIssueFieldValueSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"field\":{\"__typename\": \"ProjectV2Field\", \"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
                    + "\"issueFieldValue\":{\"__typename\": \"IssueFieldDateValue\", \"id\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitHubProjectV2ItemIssueFieldValueSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.field(
                child -> child.on(GitHubProjectV2FieldSelector.class, GitHubProjectV2FieldSelector::createdAt)));
        values.add(selector.issueFieldValue(
                child -> child.on(GitHubIssueFieldDateValueSelector.class, GitHubIssueFieldDateValueSelector::id)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubProjectV2ItemIssueFieldValueSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubProjectV2ItemIssueFieldValueSelectorImpl::new,
                GitHubProjectV2ItemIssueFieldValueSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"), "x");
    }
}
