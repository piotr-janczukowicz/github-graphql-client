package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubBlameSelector {

    <R extends @Nullable Object> List<R> ranges(Function<GitHubBlameRangeSelector, R> selection);
}
