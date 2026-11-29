package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UnmarkIssueAsDuplicatePayload(
        String canonicalId, @Nullable String clientMutationId, String duplicateId) {
    public UnmarkIssueAsDuplicatePayload {
        requireNonNull(canonicalId, "canonicalId");
        requireNonNull(duplicateId, "duplicateId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("canonicalId", canonicalId)
                .value("clientMutationId", clientMutationId)
                .value("duplicateId", duplicateId)
                .build();
    }
}
