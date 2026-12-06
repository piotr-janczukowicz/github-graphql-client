package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeColor;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPendingTypeSuggestionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"actor\":{\"avatarUrl\": \"x\"}" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"id\":\"x\"" + "," + "\"issueType\":{\"color\": \"BLUE\"}" + "," + "\"rationale\":\"x\"" + ","
                    + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitHubPendingTypeSuggestionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actor(GitHubActorSelector::avatarUrl));
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.issueType(GitHubIssueTypeSelector::color));
        values.add(selector.rationale());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubPendingTypeSuggestionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPendingTypeSuggestionSelectorImpl::new,
                GitHubPendingTypeSuggestionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        GitHubIssueTypeColor.BLUE,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
