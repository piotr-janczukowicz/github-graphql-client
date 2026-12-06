package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionCalendarMonthSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;

final class GitHubContributionCalendarMonthSelectorImpl implements GitHubContributionCalendarMonthSelector {

    private final Cursor cursor;

    GitHubContributionCalendarMonthSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public LocalDate firstDay() {
        return cursor.requiredScalar("firstDay", LeafType.LOCAL_DATE);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public int totalWeeks() {
        return cursor.requiredScalar("totalWeeks", LeafType.INT);
    }

    @Override
    public int year() {
        return cursor.requiredScalar("year", LeafType.INT);
    }
}
