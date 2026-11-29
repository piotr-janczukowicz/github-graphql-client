package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface CreateIssueFieldPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R issueField(Function<IssueFieldsSelector, R> selection);
}
