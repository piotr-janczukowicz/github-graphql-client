package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionCalendarDaySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubContributionCalendarWeekSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"contributionDays\":[{\"color\": \"x\"}]" + "," + "\"firstDay\":\"2024-05-01\"" + "}";

    private static List<Object> readWithArguments(final GitHubContributionCalendarWeekSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.contributionDays(GitHubContributionCalendarDaySelector::color));
        values.add(selector.firstDay());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubContributionCalendarWeekSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubContributionCalendarWeekSelectorImpl::new,
                GitHubContributionCalendarWeekSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), LocalDate.of(2024, 5, 1));
    }
}
