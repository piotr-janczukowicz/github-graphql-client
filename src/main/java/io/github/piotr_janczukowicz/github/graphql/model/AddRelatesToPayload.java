package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record AddRelatesToPayload(@Nullable String clientMutationId, String issueId, String relatedIssueId) {
    public AddRelatesToPayload {
        requireNonNull(issueId, "issueId");
        requireNonNull(relatedIssueId, "relatedIssueId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("issueId", issueId)
                .value("relatedIssueId", relatedIssueId)
                .build();
    }
}
