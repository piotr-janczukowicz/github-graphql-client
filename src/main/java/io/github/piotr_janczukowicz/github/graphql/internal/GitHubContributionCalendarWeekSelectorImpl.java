package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionCalendarDaySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionCalendarWeekSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubContributionCalendarWeekSelectorImpl implements GitHubContributionCalendarWeekSelector {

    private final Cursor cursor;

    GitHubContributionCalendarWeekSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> contributionDays(
            final Function<GitHubContributionCalendarDaySelector, R> selection) {
        return cursor.requiredList(
                "contributionDays", child -> selection.apply(new GitHubContributionCalendarDaySelectorImpl(child)));
    }

    @Override
    public LocalDate firstDay() {
        return cursor.requiredScalar("firstDay", LeafType.LOCAL_DATE);
    }
}
