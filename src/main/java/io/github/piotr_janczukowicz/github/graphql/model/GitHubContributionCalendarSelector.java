package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubContributionCalendarSelector {

    List<String> colors();

    boolean isHalloween();

    <R extends @Nullable Object> List<R> months(Function<GitHubContributionCalendarMonthSelector, R> selection);

    int totalContributions();

    <R extends @Nullable Object> List<R> weeks(Function<GitHubContributionCalendarWeekSelector, R> selection);
}
