package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedPullRequestContributionSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreatedPullRequestOrRestrictedContributionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"isRestricted\":true" + "," + "\"__typename\":\"CreatedPullRequestContribution\"" + "}";

    private static List<Object> readWithArguments(
            final GitHubCreatedPullRequestOrRestrictedContributionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(
                GitHubCreatedPullRequestContributionSelector.class,
                GitHubCreatedPullRequestContributionSelector::isRestricted));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCreatedPullRequestOrRestrictedContributionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubCreatedPullRequestOrRestrictedContributionSelectorImpl::new,
                GitHubCreatedPullRequestOrRestrictedContributionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true);
    }
}
