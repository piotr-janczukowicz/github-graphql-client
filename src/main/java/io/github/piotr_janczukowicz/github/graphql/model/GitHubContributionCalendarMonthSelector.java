package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.LocalDate;

public interface GitHubContributionCalendarMonthSelector {

    LocalDate firstDay();

    String name();

    int totalWeeks();

    int year();
}
