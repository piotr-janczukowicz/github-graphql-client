package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubEnvironmentSelector {

    @Nullable Integer databaseId();

    String id();

    @Nullable Boolean isPinned();

    <R extends @Nullable Object> @Nullable R latestCompletedDeployment(Function<GitHubDeploymentSelector, R> selection);

    String name();

    @Nullable Integer pinnedPosition();

    <R extends @Nullable Object> Connection<R> protectionRules(
            Paging paging, Function<GitHubDeploymentProtectionRuleSelector, R> selection);
}
