package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface SponsorsGoalSelector {

    @Nullable String description();

    SponsorsGoalKind kind();

    int percentComplete();

    int targetValue();

    String title();
}
