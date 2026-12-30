package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPlanningStatusSelector {

    <R extends @Nullable Object> R category(Function<GitHubPlanningStatusCategorySelector, R> selection);

    String id();

    String name();
}
