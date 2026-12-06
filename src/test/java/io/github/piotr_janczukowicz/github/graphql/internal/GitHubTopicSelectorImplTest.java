package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryAffiliation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTopicRelatedTopicsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTopicRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTopicSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTopicStargazersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubTopicSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"relatedTopics\":[{\"id\": \"x\"}]" + ","
                    + "\"repositories\":{\"nodes\": [{\"allowUpdateBranch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"stargazerCount\":1" + ","
                    + "\"stargazers\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"viewerHasStarred\":true" + "}";

    private static List<Object> readWithArguments(final GitHubTopicSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.relatedTopics(
                GitHubTopicRelatedTopicsFilterBuilder.builder().first(1).build(), GitHubTopicSelector::id));
        values.add(selector.repositories(
                Paging.first(1),
                GitHubTopicRepositoriesFilterBuilder.builder()
                        .affiliations(List.of(GitHubRepositoryAffiliation.COLLABORATOR))
                        .hasIssuesEnabled(true)
                        .isLocked(true)
                        .orderBy(GitHubRepositoryOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubRepositoryOrderField.CREATED_AT)
                                .build())
                        .ownerAffiliations(List.of(GitHubRepositoryAffiliation.COLLABORATOR))
                        .privacy(GitHubRepositoryPrivacy.PRIVATE)
                        .sponsorableOnly(true)
                        .visibility(GitHubRepositoryVisibility.INTERNAL)
                        .build(),
                GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.stargazerCount());
        values.add(selector.stargazers(
                Paging.first(1),
                GitHubTopicStargazersFilterBuilder.builder()
                        .orderBy(GitHubStarOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubStarOrderField.STARRED_AT)
                                .build())
                        .build(),
                GitHubUserSelector::anyPinnableItems));
        values.add(selector.viewerHasStarred());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubTopicSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.relatedTopics(GitHubTopicSelector::id));
        values.add(selector.repositories(Paging.first(1), GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.stargazers(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubTopicSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubTopicSelectorImpl::new, GitHubTopicSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        List.of("x"),
                        new Connection<>(List.of(true), false, null),
                        1,
                        new Connection<>(List.of(true), false, null),
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubTopicSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubTopicSelectorImpl::new, GitHubTopicSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null));
    }
}
