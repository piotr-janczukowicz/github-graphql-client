package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryAffiliation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerAvatarUrlFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerRepositoryFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryOwnerSelectorImplTest {

    private static final String RESPONSE = "{" + "\"avatarUrl\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"login\":\"x\""
            + ","
            + "\"repositories\":{\"nodes\": [{\"allowUpdateBranch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repository\":{\"allowUpdateBranch\": true}" + "," + "\"resourcePath\":\"x\"" + ","
            + "\"url\":\"x\"" + "," + "\"anyPinnableItems\":true" + "," + "\"__typename\":\"Organization\"" + "}";

    private static List<Object> readWithArguments(final GitHubRepositoryOwnerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.avatarUrl(
                GitHubRepositoryOwnerAvatarUrlFilterBuilder.builder().size(1).build()));
        values.add(selector.id());
        values.add(selector.login());
        values.add(selector.repositories(
                Paging.first(1),
                GitHubRepositoryOwnerRepositoriesFilterBuilder.builder()
                        .affiliations(List.of(GitHubRepositoryAffiliation.COLLABORATOR))
                        .hasIssuesEnabled(true)
                        .isArchived(true)
                        .isFork(true)
                        .isLocked(true)
                        .orderBy(GitHubRepositoryOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubRepositoryOrderField.CREATED_AT)
                                .build())
                        .ownerAffiliations(List.of(GitHubRepositoryAffiliation.COLLABORATOR))
                        .privacy(GitHubRepositoryPrivacy.PRIVATE)
                        .visibility(GitHubRepositoryVisibility.INTERNAL)
                        .build(),
                GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.repository(
                "x",
                GitHubRepositoryOwnerRepositoryFilterBuilder.builder()
                        .followRenames(true)
                        .build(),
                GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.resourcePath());
        values.add(selector.url());
        values.add(selector.on(GitHubOrganizationSelector.class, GitHubOrganizationSelector::anyPinnableItems));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubRepositoryOwnerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.avatarUrl());
        values.add(selector.repositories(Paging.first(1), GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.repository("x", GitHubRepositorySelector::allowUpdateBranch));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRepositoryOwnerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRepositoryOwnerSelectorImpl::new,
                GitHubRepositoryOwnerSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly("x", "x", "x", new Connection<>(List.of(true), false, null), true, "x", "x", true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubRepositoryOwnerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRepositoryOwnerSelectorImpl::new,
                GitHubRepositoryOwnerSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly("x", new Connection<>(List.of(true), false, null), true);
    }
}
