package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionCalendarMonthSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionCalendarSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionCalendarWeekSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubContributionCalendarSelectorImpl implements GitHubContributionCalendarSelector {

    private final Cursor cursor;

    GitHubContributionCalendarSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> colors() {
        return cursor.requiredScalarList("colors", LeafType.STRING);
    }

    @Override
    public boolean isHalloween() {
        return cursor.requiredScalar("isHalloween", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> months(
            final Function<GitHubContributionCalendarMonthSelector, R> selection) {
        return cursor.requiredList(
                "months", child -> selection.apply(new GitHubContributionCalendarMonthSelectorImpl(child)));
    }

    @Override
    public int totalContributions() {
        return cursor.requiredScalar("totalContributions", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> weeks(
            final Function<GitHubContributionCalendarWeekSelector, R> selection) {
        return cursor.requiredList(
                "weeks", child -> selection.apply(new GitHubContributionCalendarWeekSelectorImpl(child)));
    }
}
