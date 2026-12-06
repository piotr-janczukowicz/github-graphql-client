package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionLevel;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubContributionCalendarDaySelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"color\":\"x\"" + "," + "\"contributionCount\":1" + "," + "\"contributionLevel\":\"FIRST_QUARTILE\""
                    + "," + "\"date\":\"2024-05-01\"" + "," + "\"weekday\":1" + "}";

    private static List<Object> readWithArguments(final GitHubContributionCalendarDaySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.color());
        values.add(selector.contributionCount());
        values.add(selector.contributionLevel());
        values.add(selector.date());
        values.add(selector.weekday());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubContributionCalendarDaySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubContributionCalendarDaySelectorImpl::new,
                GitHubContributionCalendarDaySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1, GitHubContributionLevel.FIRST_QUARTILE, LocalDate.of(2024, 5, 1), 1);
    }
}
