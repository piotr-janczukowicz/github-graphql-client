package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.LocalDate;

public interface GitHubContributionCalendarDaySelector {

    String color();

    int contributionCount();

    GitHubContributionLevel contributionLevel();

    LocalDate date();

    int weekday();
}
