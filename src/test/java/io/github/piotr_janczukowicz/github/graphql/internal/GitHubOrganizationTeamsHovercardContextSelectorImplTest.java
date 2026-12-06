package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrganizationTeamsHovercardContextSelectorImplTest {

    private static final String RESPONSE = "{" + "\"message\":\"x\"" + "," + "\"octicon\":\"x\"" + ","
            + "\"relevantTeams\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"teamsResourcePath\":\"x\"" + "," + "\"teamsUrl\":\"x\"" + "," + "\"totalTeamCount\":1" + "}";

    private static List<Object> readWithArguments(final GitHubOrganizationTeamsHovercardContextSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.message());
        values.add(selector.octicon());
        values.add(selector.relevantTeams(Paging.first(1), GitHubTeamSelector::avatarUrl));
        values.add(selector.teamsResourcePath());
        values.add(selector.teamsUrl());
        values.add(selector.totalTeamCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubOrganizationTeamsHovercardContextSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubOrganizationTeamsHovercardContextSelectorImpl::new,
                GitHubOrganizationTeamsHovercardContextSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", new Connection<>(List.of("x"), false, null), "x", "x", 1);
    }
}
