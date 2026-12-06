package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPendingFieldSuggestionSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    Instant createdAt();

    String id();

    <R extends @Nullable Object> @Nullable R issueField(Function<GitHubIssueFieldsSelector, R> selection);

    @Nullable String rationale();

    @Nullable String suggestedValue();

    @Nullable Instant updatedAt();
}
