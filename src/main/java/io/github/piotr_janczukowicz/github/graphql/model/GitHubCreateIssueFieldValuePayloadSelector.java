package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubCreateIssueFieldValuePayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R issue(Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueFieldValue(Function<GitHubIssueFieldValueSelector, R> selection);
}
