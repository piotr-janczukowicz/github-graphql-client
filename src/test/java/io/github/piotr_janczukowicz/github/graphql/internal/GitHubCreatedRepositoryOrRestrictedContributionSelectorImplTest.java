package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedRepositoryContributionSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreatedRepositoryOrRestrictedContributionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"isRestricted\":true" + "," + "\"__typename\":\"CreatedRepositoryContribution\"" + "}";

    private static List<Object> readWithArguments(
            final GitHubCreatedRepositoryOrRestrictedContributionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(
                GitHubCreatedRepositoryContributionSelector.class,
                GitHubCreatedRepositoryContributionSelector::isRestricted));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCreatedRepositoryOrRestrictedContributionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubCreatedRepositoryOrRestrictedContributionSelectorImpl::new,
                GitHubCreatedRepositoryOrRestrictedContributionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true);
    }
}
