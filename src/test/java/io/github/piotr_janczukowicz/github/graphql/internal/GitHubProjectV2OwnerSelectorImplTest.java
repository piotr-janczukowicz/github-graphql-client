package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2OrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2OrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2OwnerProjectsV2FilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2PermissionLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProjectV2OwnerSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"projectV2\":{\"closed\": true}" + ","
            + "\"projectsV2\":{\"nodes\": [{\"closed\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"activeLockReason\":\"OFF_TOPIC\"" + "," + "\"__typename\":\"Issue\"" + "}";

    private static List<Object> readWithArguments(final GitHubProjectV2OwnerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.projectV2(1, GitHubProjectV2Selector::closed));
        values.add(selector.projectsV2(
                Paging.first(1),
                GitHubProjectV2OwnerProjectsV2FilterBuilder.builder()
                        .minPermissionLevel(GitHubProjectV2PermissionLevel.ADMIN)
                        .orderBy(GitHubProjectV2OrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubProjectV2OrderField.CREATED_AT)
                                .build())
                        .query("x")
                        .build(),
                GitHubProjectV2Selector::closed));
        values.add(selector.on(GitHubIssueSelector.class, GitHubIssueSelector::activeLockReason));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubProjectV2OwnerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.projectsV2(Paging.first(1), GitHubProjectV2Selector::closed));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubProjectV2OwnerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubProjectV2OwnerSelectorImpl::new,
                GitHubProjectV2OwnerSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly("x", true, new Connection<>(List.of(true), false, null), GitHubLockReason.OFF_TOPIC);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubProjectV2OwnerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubProjectV2OwnerSelectorImpl::new,
                GitHubProjectV2OwnerSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(true), false, null));
    }
}
