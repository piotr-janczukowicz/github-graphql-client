package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactableReactionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionContent;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionGroupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubReactableSelectorImplTest {

    private static final String RESPONSE = "{" + "\"databaseId\":1" + "," + "\"id\":\"x\"" + ","
            + "\"reactionGroups\":[{\"content\": \"CONFUSED\"}]" + ","
            + "\"reactions\":{\"nodes\": [{\"content\": \"CONFUSED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"viewerCanReact\":true" + "," + "\"authorAssociation\":\"COLLABORATOR\"" + ","
            + "\"__typename\":\"CommitComment\"" + "}";

    private static List<Object> readWithArguments(final GitHubReactableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.databaseId());
        values.add(selector.id());
        values.add(selector.reactionGroups(GitHubReactionGroupSelector::content));
        values.add(selector.reactions(
                Paging.first(1),
                GitHubReactableReactionsFilterBuilder.builder()
                        .content(GitHubReactionContent.CONFUSED)
                        .orderBy(GitHubReactionOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubReactionOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubReactionSelector::content));
        values.add(selector.viewerCanReact());
        values.add(selector.on(GitHubCommitCommentSelector.class, GitHubCommitCommentSelector::authorAssociation));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubReactableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.reactions(Paging.first(1), GitHubReactionSelector::content));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubReactableSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubReactableSelectorImpl::new, GitHubReactableSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1,
                        "x",
                        List.of(GitHubReactionContent.CONFUSED),
                        new Connection<>(List.of(GitHubReactionContent.CONFUSED), false, null),
                        true,
                        GitHubCommentAuthorAssociation.COLLABORATOR);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubReactableSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubReactableSelectorImpl::new, GitHubReactableSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(GitHubReactionContent.CONFUSED), false, null));
    }
}
