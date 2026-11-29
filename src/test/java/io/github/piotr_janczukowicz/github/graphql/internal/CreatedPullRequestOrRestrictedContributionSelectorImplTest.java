package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.CreatedPullRequestContributionSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class CreatedPullRequestOrRestrictedContributionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"isRestricted\":true" + "," + "\"__typename\":\"CreatedPullRequestContribution\"" + "}";

    private static List<Object> readWithArguments(
            final CreatedPullRequestOrRestrictedContributionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(
                CreatedPullRequestContributionSelector.class, CreatedPullRequestContributionSelector::isRestricted));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final CreatedPullRequestOrRestrictedContributionSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                CreatedPullRequestOrRestrictedContributionSelectorImpl::new,
                CreatedPullRequestOrRestrictedContributionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true);
    }
}
