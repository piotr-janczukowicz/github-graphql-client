package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAssignableSuggestedActorsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBotSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAssignableSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"assignedActors\":{\"nodes\": [{\"__typename\": \"Bot\", \"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"assignees\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"suggestedActors\":{\"nodes\": [{\"__typename\": \"Bot\", \"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"viewerCanAssign\":true" + "," + "\"activeLockReason\":\"OFF_TOPIC\"" + ","
            + "\"__typename\":\"Issue\"" + "}";

    private static List<Object> readWithArguments(final GitHubAssignableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.assignedActors(
                Paging.first(1), child -> child.on(GitHubBotSelector.class, GitHubBotSelector::avatarUrl)));
        values.add(selector.assignees(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.suggestedActors(
                Paging.first(1),
                GitHubAssignableSuggestedActorsFilterBuilder.builder()
                        .query("x")
                        .build(),
                child -> child.on(GitHubBotSelector.class, GitHubBotSelector::avatarUrl)));
        values.add(selector.viewerCanAssign());
        values.add(selector.on(GitHubIssueSelector.class, GitHubIssueSelector::activeLockReason));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubAssignableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.suggestedActors(
                Paging.first(1), child -> child.on(GitHubBotSelector.class, GitHubBotSelector::avatarUrl)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubAssignableSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubAssignableSelectorImpl::new, GitHubAssignableSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        true,
                        GitHubLockReason.OFF_TOPIC);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubAssignableSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubAssignableSelectorImpl::new, GitHubAssignableSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
