package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface UpdateIssueTypePayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R issueType(Function<IssueTypeSelector, R> selection);
}
