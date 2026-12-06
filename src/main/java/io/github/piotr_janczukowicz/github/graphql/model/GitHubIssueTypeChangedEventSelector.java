package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubIssueTypeChangedEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    Instant createdAt();

    String id();

    <R extends @Nullable Object> @Nullable R intent(Function<GitHubIssueUpdateIntentSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueType(Function<GitHubIssueTypeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R prevIssueType(Function<GitHubIssueTypeSelector, R> selection);
}
