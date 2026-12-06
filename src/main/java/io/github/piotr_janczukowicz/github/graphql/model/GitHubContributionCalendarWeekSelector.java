package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubContributionCalendarWeekSelector {

    <R extends @Nullable Object> List<R> contributionDays(Function<GitHubContributionCalendarDaySelector, R> selection);

    LocalDate firstDay();
}
