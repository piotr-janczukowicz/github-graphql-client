package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRepositoryPropertyConditionTargetSelector {

    <R extends @Nullable Object> List<R> exclude(Function<GitHubPropertyTargetDefinitionSelector, R> selection);

    <R extends @Nullable Object> List<R> include(Function<GitHubPropertyTargetDefinitionSelector, R> selection);
}
