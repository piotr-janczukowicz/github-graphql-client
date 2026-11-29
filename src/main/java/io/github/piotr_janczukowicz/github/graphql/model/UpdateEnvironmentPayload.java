package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateEnvironmentPayload(
        @Nullable String clientMutationId,
        String environmentId,
        @Nullable Boolean preventSelfReview,
        @Nullable List<String> reviewers,
        @Nullable Integer waitTimer) {
    public UpdateEnvironmentPayload {
        requireNonNull(environmentId, "environmentId");
        reviewers = ListUtils.copy(reviewers);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("environmentId", environmentId)
                .value("preventSelfReview", preventSelfReview)
                .value("reviewers", reviewers)
                .value("waitTimer", waitTimer)
                .build();
    }
}
