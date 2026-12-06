package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRepositoryRuleSelector {

    String id();

    <R extends @Nullable Object> @Nullable R parameters(Function<GitHubRuleParametersSelector, R> selection);

    <R extends @Nullable Object> @Nullable R repositoryRuleset(Function<GitHubRepositoryRulesetSelector, R> selection);

    GitHubRepositoryRuleType type();
}
