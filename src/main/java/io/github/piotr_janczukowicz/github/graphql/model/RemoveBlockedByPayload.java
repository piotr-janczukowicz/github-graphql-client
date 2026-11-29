package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RemoveBlockedByPayload(
        String blockingIssueId, @Nullable String clientMutationId, String issueId) {
    public RemoveBlockedByPayload {
        requireNonNull(blockingIssueId, "blockingIssueId");
        requireNonNull(issueId, "issueId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("blockingIssueId", blockingIssueId)
                .value("clientMutationId", clientMutationId)
                .value("issueId", issueId)
                .build();
    }
}
