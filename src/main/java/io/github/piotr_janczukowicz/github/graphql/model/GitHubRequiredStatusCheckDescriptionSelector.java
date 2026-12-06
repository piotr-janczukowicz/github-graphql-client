package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRequiredStatusCheckDescriptionSelector {

    <R extends @Nullable Object> @Nullable R app(Function<GitHubAppSelector, R> selection);

    String context();
}
