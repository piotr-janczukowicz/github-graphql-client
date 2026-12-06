package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedPullRequestReviewContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewContributionsByRepositoryContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestReviewContributionsByRepositorySelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"contributions\":{\"nodes\": [{\"isRestricted\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repository\":{\"allowUpdateBranch\": true}" + "}";

    private static List<Object> readWithArguments(
            final GitHubPullRequestReviewContributionsByRepositorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.contributions(
                Paging.first(1),
                GitHubPullRequestReviewContributionsByRepositoryContributionsFilterBuilder.builder()
                        .orderBy(GitHubContributionOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .build())
                        .build(),
                GitHubCreatedPullRequestReviewContributionSelector::isRestricted));
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitHubPullRequestReviewContributionsByRepositorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.contributions(
                Paging.first(1), GitHubCreatedPullRequestReviewContributionSelector::isRestricted));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubPullRequestReviewContributionsByRepositorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPullRequestReviewContributionsByRepositorySelectorImpl::new,
                GitHubPullRequestReviewContributionsByRepositorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(true), false, null), true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubPullRequestReviewContributionsByRepositorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPullRequestReviewContributionsByRepositorySelectorImpl::new,
                GitHubPullRequestReviewContributionsByRepositorySelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(true), false, null));
    }
}
