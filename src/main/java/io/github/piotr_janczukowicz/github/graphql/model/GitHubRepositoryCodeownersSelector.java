package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRepositoryCodeownersSelector {

    <R extends @Nullable Object> List<R> errors(Function<GitHubRepositoryCodeownersErrorSelector, R> selection);
}
