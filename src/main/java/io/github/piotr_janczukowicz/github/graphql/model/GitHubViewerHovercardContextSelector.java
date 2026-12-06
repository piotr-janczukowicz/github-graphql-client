package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubViewerHovercardContextSelector {

    String message();

    String octicon();

    <R extends @Nullable Object> R viewer(Function<GitHubUserSelector, R> selection);
}
