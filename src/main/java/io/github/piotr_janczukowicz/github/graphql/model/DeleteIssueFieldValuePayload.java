package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record DeleteIssueFieldValuePayload(@Nullable String clientMutationId, String fieldId, String issueId) {
    public DeleteIssueFieldValuePayload {
        requireNonNull(fieldId, "fieldId");
        requireNonNull(issueId, "issueId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fieldId", fieldId)
                .value("issueId", issueId)
                .build();
    }
}
