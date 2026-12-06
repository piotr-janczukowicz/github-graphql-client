package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionCalendarMonthSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionCalendarWeekSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubContributionCalendarSelectorImplTest {

    private static final String RESPONSE = "{" + "\"colors\":[\"x\"]" + "," + "\"isHalloween\":true" + ","
            + "\"months\":[{\"firstDay\": \"2024-05-01\"}]" + "," + "\"totalContributions\":1" + ","
            + "\"weeks\":[{\"firstDay\": \"2024-05-01\"}]" + "}";

    private static List<Object> readWithArguments(final GitHubContributionCalendarSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.colors());
        values.add(selector.isHalloween());
        values.add(selector.months(GitHubContributionCalendarMonthSelector::firstDay));
        values.add(selector.totalContributions());
        values.add(selector.weeks(GitHubContributionCalendarWeekSelector::firstDay));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubContributionCalendarSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubContributionCalendarSelectorImpl::new,
                GitHubContributionCalendarSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"), true, List.of(LocalDate.of(2024, 5, 1)), 1, List.of(LocalDate.of(2024, 5, 1)));
    }
}
