package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubSetIssueFieldValuePayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R issue(Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> List<R> issueFieldValues(Function<GitHubIssueFieldValueSelector, R> selection);
}
