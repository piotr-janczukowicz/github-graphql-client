package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedIssueContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueContributionsByRepositoryContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueContributionsByRepositorySelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"contributions\":{\"nodes\": [{\"isRestricted\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repository\":{\"allowUpdateBranch\": true}" + "}";

    private static List<Object> readWithArguments(final GitHubIssueContributionsByRepositorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.contributions(
                Paging.first(1),
                GitHubIssueContributionsByRepositoryContributionsFilterBuilder.builder()
                        .orderBy(GitHubContributionOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .build())
                        .build(),
                GitHubCreatedIssueContributionSelector::isRestricted));
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubIssueContributionsByRepositorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.contributions(Paging.first(1), GitHubCreatedIssueContributionSelector::isRestricted));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubIssueContributionsByRepositorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubIssueContributionsByRepositorySelectorImpl::new,
                GitHubIssueContributionsByRepositorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(true), false, null), true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubIssueContributionsByRepositorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubIssueContributionsByRepositorySelectorImpl::new,
                GitHubIssueContributionsByRepositorySelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(true), false, null));
    }
}
