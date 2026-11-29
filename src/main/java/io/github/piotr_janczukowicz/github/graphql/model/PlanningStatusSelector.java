package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;

public interface PlanningStatusSelector {

    <R> R category(Function<PlanningStatusCategorySelector, R> selection);

    String id();

    String name();
}
