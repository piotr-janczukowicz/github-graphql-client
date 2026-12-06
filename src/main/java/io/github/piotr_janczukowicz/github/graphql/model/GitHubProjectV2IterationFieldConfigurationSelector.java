package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubProjectV2IterationFieldConfigurationSelector {

    <R extends @Nullable Object> List<R> completedIterations(
            Function<GitHubProjectV2IterationFieldIterationSelector, R> selection);

    int duration();

    <R extends @Nullable Object> List<R> iterations(
            Function<GitHubProjectV2IterationFieldIterationSelector, R> selection);

    int startDay();
}
