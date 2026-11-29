package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.CreatedIssueContributionSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class CreatedIssueOrRestrictedContributionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"isRestricted\":true" + "," + "\"__typename\":\"CreatedIssueContribution\"" + "}";

    private static List<Object> readWithArguments(final CreatedIssueOrRestrictedContributionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(CreatedIssueContributionSelector.class, CreatedIssueContributionSelector::isRestricted));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final CreatedIssueOrRestrictedContributionSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                CreatedIssueOrRestrictedContributionSelectorImpl::new,
                CreatedIssueOrRestrictedContributionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true);
    }
}
