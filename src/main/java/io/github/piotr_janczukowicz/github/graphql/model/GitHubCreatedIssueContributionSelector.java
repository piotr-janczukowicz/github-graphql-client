package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubCreatedIssueContributionSelector {

    boolean isRestricted();

    <R extends @Nullable Object> R issue(Function<GitHubIssueSelector, R> selection);

    Instant occurredAt();

    String resourcePath();

    String url();

    <R extends @Nullable Object> R user(Function<GitHubUserSelector, R> selection);
}
