package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRequiredStatusChecksParametersSelector {

    boolean doNotEnforceOnCreate();

    <R extends @Nullable Object> List<R> requiredStatusChecks(
            Function<GitHubStatusCheckConfigurationSelector, R> selection);

    boolean strictRequiredStatusChecksPolicy();
}
