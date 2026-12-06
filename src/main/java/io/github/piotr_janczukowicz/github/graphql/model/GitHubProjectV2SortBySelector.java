package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubProjectV2SortBySelector {

    GitHubOrderDirection direction();

    <R extends @Nullable Object> R field(Function<GitHubProjectV2FieldSelector, R> selection);
}
