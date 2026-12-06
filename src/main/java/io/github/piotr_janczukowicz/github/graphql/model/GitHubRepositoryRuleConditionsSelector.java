package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRepositoryRuleConditionsSelector {

    <R extends @Nullable Object> @Nullable R organizationProperty(
            Function<GitHubOrganizationPropertyConditionTargetSelector, R> selection);

    <R extends @Nullable Object> @Nullable R refName(Function<GitHubRefNameConditionTargetSelector, R> selection);

    <R extends @Nullable Object> @Nullable R repositoryId(
            Function<GitHubRepositoryIdConditionTargetSelector, R> selection);

    <R extends @Nullable Object> @Nullable R repositoryName(
            Function<GitHubRepositoryNameConditionTargetSelector, R> selection);

    <R extends @Nullable Object> @Nullable R repositoryProperty(
            Function<GitHubRepositoryPropertyConditionTargetSelector, R> selection);
}
