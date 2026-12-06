package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitContributionOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitContributionOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitContributionsByRepositoryContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedCommitContributionSelector;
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
class GitHubCommitContributionsByRepositorySelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"contributions\":{\"nodes\": [{\"commitCount\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repository\":{\"allowUpdateBranch\": true}" + "," + "\"resourcePath\":\"x\"" + ","
            + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubCommitContributionsByRepositorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.contributions(
                Paging.first(1),
                GitHubCommitContributionsByRepositoryContributionsFilterBuilder.builder()
                        .orderBy(GitHubCommitContributionOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubCommitContributionOrderField.COMMIT_COUNT)
                                .build())
                        .build(),
                GitHubCreatedCommitContributionSelector::commitCount));
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.resourcePath());
        values.add(selector.url());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubCommitContributionsByRepositorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.contributions(Paging.first(1), GitHubCreatedCommitContributionSelector::commitCount));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCommitContributionsByRepositorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubCommitContributionsByRepositorySelectorImpl::new,
                GitHubCommitContributionsByRepositorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(1), false, null), true, "x", "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubCommitContributionsByRepositorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubCommitContributionsByRepositorySelectorImpl::new,
                GitHubCommitContributionsByRepositorySelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(1), false, null));
    }
}
