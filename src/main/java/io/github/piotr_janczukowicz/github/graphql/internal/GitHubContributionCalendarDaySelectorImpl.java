package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionCalendarDaySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionLevel;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;

final class GitHubContributionCalendarDaySelectorImpl implements GitHubContributionCalendarDaySelector {

    private final Cursor cursor;

    GitHubContributionCalendarDaySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String color() {
        return cursor.requiredScalar("color", LeafType.STRING);
    }

    @Override
    public int contributionCount() {
        return cursor.requiredScalar("contributionCount", LeafType.INT);
    }

    @Override
    public GitHubContributionLevel contributionLevel() {
        return cursor.requiredScalar(
                "contributionLevel",
                LeafType.ofEnum(GitHubContributionLevel::of, GitHubContributionLevel.FIRST_QUARTILE));
    }

    @Override
    public LocalDate date() {
        return cursor.requiredScalar("date", LeafType.LOCAL_DATE);
    }

    @Override
    public int weekday() {
        return cursor.requiredScalar("weekday", LeafType.INT);
    }
}
