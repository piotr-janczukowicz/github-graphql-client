package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface RemoveBlockedByPayloadSelector {

    <R> @Nullable R blockingIssue(Function<IssueSelector, R> selection);

    @Nullable String clientMutationId();

    <R> @Nullable R issue(Function<IssueSelector, R> selection);
}
