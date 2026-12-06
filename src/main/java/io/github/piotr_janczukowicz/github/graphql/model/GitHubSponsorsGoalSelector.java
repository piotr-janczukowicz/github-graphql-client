package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubSponsorsGoalSelector {

    @Nullable String description();

    GitHubSponsorsGoalKind kind();

    int percentComplete();

    int targetValue();

    String title();
}
