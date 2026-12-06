package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubTransferredEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R fromRepository(Function<GitHubRepositorySelector, R> selection);

    String id();

    <R extends @Nullable Object> R issue(Function<GitHubIssueSelector, R> selection);
}
