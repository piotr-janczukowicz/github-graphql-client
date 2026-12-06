package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubHovercardSelector {

    <R extends @Nullable Object> List<R> contexts(Function<GitHubHovercardContextSelector, R> selection);
}
