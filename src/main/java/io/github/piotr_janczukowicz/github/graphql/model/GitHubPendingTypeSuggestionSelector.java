package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPendingTypeSuggestionSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    Instant createdAt();

    String id();

    <R extends @Nullable Object> @Nullable R issueType(Function<GitHubIssueTypeSelector, R> selection);

    @Nullable String rationale();

    @Nullable Instant updatedAt();
}
