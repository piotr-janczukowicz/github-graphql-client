package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueEventConfidenceLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldDateSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldTimelineOptionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueUpdateIntentSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueFieldChangedEventSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"actor\":{\"avatarUrl\": \"x\"}" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"id\":\"x\"" + "," + "\"intent\":{\"confidence\": \"HIGH\"}" + ","
                    + "\"issueField\":{\"__typename\": \"IssueFieldDate\", \"createdAt\": \"2024-05-01T10:15:30Z\"}"
                    + "," + "\"newColor\":\"x\"" + "," + "\"newOptions\":[{\"color\": \"x\"}]" + ","
                    + "\"newValue\":\"x\"" + "," + "\"previousColor\":\"x\"" + ","
                    + "\"previousOptions\":[{\"color\": \"x\"}]" + "," + "\"previousValue\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubIssueFieldChangedEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actor(GitHubActorSelector::avatarUrl));
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.intent(GitHubIssueUpdateIntentSelector::confidence));
        values.add(selector.issueField(
                child -> child.on(GitHubIssueFieldDateSelector.class, GitHubIssueFieldDateSelector::createdAt)));
        values.add(selector.newColor());
        values.add(selector.newOptions(GitHubIssueFieldTimelineOptionSelector::color));
        values.add(selector.newValue());
        values.add(selector.previousColor());
        values.add(selector.previousOptions(GitHubIssueFieldTimelineOptionSelector::color));
        values.add(selector.previousValue());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubIssueFieldChangedEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubIssueFieldChangedEventSelectorImpl::new,
                GitHubIssueFieldChangedEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        GitHubIssueEventConfidenceLevel.HIGH,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        List.of("x"),
                        "x",
                        "x",
                        List.of("x"),
                        "x");
    }
}
