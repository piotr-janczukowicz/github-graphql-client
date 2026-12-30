package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubPlanningStatusCategorySelector {

    String key();

    String name();

    GitHubIssueState state();

    @Nullable GitHubIssueStateReason stateReason();
}
