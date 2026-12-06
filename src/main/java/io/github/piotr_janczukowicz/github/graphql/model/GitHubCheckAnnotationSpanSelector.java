package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubCheckAnnotationSpanSelector {

    <R extends @Nullable Object> R end(Function<GitHubCheckAnnotationPositionSelector, R> selection);

    <R extends @Nullable Object> R start(Function<GitHubCheckAnnotationPositionSelector, R> selection);
}
