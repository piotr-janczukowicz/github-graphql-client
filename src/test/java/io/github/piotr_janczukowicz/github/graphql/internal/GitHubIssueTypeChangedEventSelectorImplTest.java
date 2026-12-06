package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueEventConfidenceLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeColor;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueUpdateIntentSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueTypeChangedEventSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"actor\":{\"avatarUrl\": \"x\"}" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"id\":\"x\"" + "," + "\"intent\":{\"confidence\": \"HIGH\"}" + ","
                    + "\"issueType\":{\"color\": \"BLUE\"}" + "," + "\"prevIssueType\":{\"color\": \"BLUE\"}" + "}";

    private static List<Object> readWithArguments(final GitHubIssueTypeChangedEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actor(GitHubActorSelector::avatarUrl));
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.intent(GitHubIssueUpdateIntentSelector::confidence));
        values.add(selector.issueType(GitHubIssueTypeSelector::color));
        values.add(selector.prevIssueType(GitHubIssueTypeSelector::color));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubIssueTypeChangedEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubIssueTypeChangedEventSelectorImpl::new,
                GitHubIssueTypeChangedEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        GitHubIssueEventConfidenceLevel.HIGH,
                        GitHubIssueTypeColor.BLUE,
                        GitHubIssueTypeColor.BLUE);
    }
}
