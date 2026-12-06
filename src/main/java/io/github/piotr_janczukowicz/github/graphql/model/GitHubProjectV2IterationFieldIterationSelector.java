package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.LocalDate;

public interface GitHubProjectV2IterationFieldIterationSelector {

    int duration();

    String id();

    LocalDate startDate();

    String title();

    String titleHTML();
}
