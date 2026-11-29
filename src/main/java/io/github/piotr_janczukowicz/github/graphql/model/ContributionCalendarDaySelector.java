package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.LocalDate;

public interface ContributionCalendarDaySelector {

    String color();

    int contributionCount();

    ContributionLevel contributionLevel();

    LocalDate date();

    int weekday();
}
