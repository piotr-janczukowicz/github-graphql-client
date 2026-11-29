package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface PlanningStatusCategorySelector {

    String key();

    String name();

    IssueState state();

    @Nullable IssueStateReason stateReason();
}
