package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface UpdateEnterpriseCopilotCodeReviewPolicyPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R policy(Function<EnterpriseCopilotCodeReviewPolicySelector, R> selection);
}
