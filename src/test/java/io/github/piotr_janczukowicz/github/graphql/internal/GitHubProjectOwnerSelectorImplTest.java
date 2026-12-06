package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectOwnerProjectsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectState;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubProjectOwnerSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"project\":{\"closed\": true}" + ","
            + "\"projects\":{\"nodes\": [{\"closed\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"projectsResourcePath\":\"x\"" + "," + "\"projectsUrl\":\"x\"" + ","
            + "\"viewerCanCreateProjects\":true" + "," + "\"anyPinnableItems\":true" + ","
            + "\"__typename\":\"Organization\"" + "}";

    private static List<Object> readWithArguments(final GitHubProjectOwnerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.project(1, GitHubProjectSelector::closed));
        values.add(selector.projects(
                Paging.first(1),
                GitHubProjectOwnerProjectsFilterBuilder.builder()
                        .orderBy(GitHubProjectOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubProjectOrderField.CREATED_AT)
                                .build())
                        .search("x")
                        .states(List.of(GitHubProjectState.CLOSED))
                        .build(),
                GitHubProjectSelector::closed));
        values.add(selector.projectsResourcePath());
        values.add(selector.projectsUrl());
        values.add(selector.viewerCanCreateProjects());
        values.add(selector.on(GitHubOrganizationSelector.class, GitHubOrganizationSelector::anyPinnableItems));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubProjectOwnerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.projects(Paging.first(1), GitHubProjectSelector::closed));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubProjectOwnerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubProjectOwnerSelectorImpl::new, GitHubProjectOwnerSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly("x", true, new Connection<>(List.of(true), false, null), "x", "x", true, true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubProjectOwnerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubProjectOwnerSelectorImpl::new,
                GitHubProjectOwnerSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(true), false, null));
    }
}
