package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRepositoryRulesetSelector {

    <R extends @Nullable Object> Connection<R> bypassActors(
            Paging paging, Function<GitHubRepositoryRulesetBypassActorSelector, R> selection);

    <R extends @Nullable Object> R conditions(Function<GitHubRepositoryRuleConditionsSelector, R> selection);

    Instant createdAt();

    @Nullable Integer databaseId();

    GitHubRuleEnforcement enforcement();

    String id();

    String name();

    <R extends @Nullable Object> Connection<R> rules(
            Paging paging,
            GitHubRepositoryRulesetRulesFilter filter,
            Function<GitHubRepositoryRuleSelector, R> selection);

    <R extends @Nullable Object> Connection<R> rules(
            Paging paging, Function<GitHubRepositoryRuleSelector, R> selection);

    <R extends @Nullable Object> R source(Function<GitHubRuleSourceSelector, R> selection);

    @Nullable GitHubRepositoryRulesetTarget target();

    Instant updatedAt();
}
