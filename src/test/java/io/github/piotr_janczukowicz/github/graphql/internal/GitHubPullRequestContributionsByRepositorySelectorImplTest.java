package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedPullRequestContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestContributionsByRepositoryContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestContributionsByRepositorySelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"contributions\":{\"nodes\": [{\"isRestricted\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repository\":{\"allowUpdateBranch\": true}" + "}";

    private static List<Object> readWithArguments(
            final GitHubPullRequestContributionsByRepositorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.contributions(
                Paging.first(1),
                GitHubPullRequestContributionsByRepositoryContributionsFilterBuilder.builder()
                        .orderBy(GitHubContributionOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .build())
                        .build(),
                GitHubCreatedPullRequestContributionSelector::isRestricted));
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitHubPullRequestContributionsByRepositorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.contributions(Paging.first(1), GitHubCreatedPullRequestContributionSelector::isRestricted));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubPullRequestContributionsByRepositorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPullRequestContributionsByRepositorySelectorImpl::new,
                GitHubPullRequestContributionsByRepositorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(true), false, null), true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubPullRequestContributionsByRepositorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPullRequestContributionsByRepositorySelectorImpl::new,
                GitHubPullRequestContributionsByRepositorySelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(true), false, null));
    }
}
