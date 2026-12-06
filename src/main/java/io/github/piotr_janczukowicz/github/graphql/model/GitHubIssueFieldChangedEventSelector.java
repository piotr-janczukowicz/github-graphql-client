package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubIssueFieldChangedEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    Instant createdAt();

    String id();

    <R extends @Nullable Object> @Nullable R intent(Function<GitHubIssueUpdateIntentSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueField(Function<GitHubIssueFieldsSelector, R> selection);

    @Nullable String newColor();

    <R extends @Nullable Object> List<R> newOptions(Function<GitHubIssueFieldTimelineOptionSelector, R> selection);

    @Nullable String newValue();

    @Nullable String previousColor();

    <R extends @Nullable Object> List<R> previousOptions(Function<GitHubIssueFieldTimelineOptionSelector, R> selection);

    @Nullable String previousValue();
}
