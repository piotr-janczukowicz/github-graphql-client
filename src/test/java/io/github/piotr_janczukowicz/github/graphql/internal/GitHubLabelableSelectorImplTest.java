package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelableLabelsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubLabelableSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"labels\":{\"nodes\": [{\"color\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"viewerCanLabel\":true" + "," + "\"activeLockReason\":\"OFF_TOPIC\"" + ","
            + "\"__typename\":\"Discussion\"" + "}";

    private static List<Object> readWithArguments(final GitHubLabelableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.labels(
                Paging.first(1),
                GitHubLabelableLabelsFilterBuilder.builder()
                        .orderBy(GitHubLabelOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubLabelOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubLabelSelector::color));
        values.add(selector.viewerCanLabel());
        values.add(selector.on(GitHubDiscussionSelector.class, GitHubDiscussionSelector::activeLockReason));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubLabelableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.labels(Paging.first(1), GitHubLabelSelector::color));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubLabelableSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubLabelableSelectorImpl::new, GitHubLabelableSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of("x"), false, null), true, GitHubLockReason.OFF_TOPIC);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubLabelableSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubLabelableSelectorImpl::new, GitHubLabelableSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
