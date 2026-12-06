package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubIssueFieldAddedEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    @Nullable String color();

    Instant createdAt();

    String id();

    <R extends @Nullable Object> @Nullable R intent(Function<GitHubIssueUpdateIntentSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueField(Function<GitHubIssueFieldsSelector, R> selection);

    <R extends @Nullable Object> List<R> options(Function<GitHubIssueFieldTimelineOptionSelector, R> selection);

    @Nullable String value();
}
