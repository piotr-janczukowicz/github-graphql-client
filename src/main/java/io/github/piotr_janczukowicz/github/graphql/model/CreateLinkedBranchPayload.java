package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateLinkedBranchPayload(
        @Nullable String clientMutationId,
        String issueId,
        @Nullable String name,
        String oid,
        @Nullable String repositoryId) {
    public CreateLinkedBranchPayload {
        requireNonNull(issueId, "issueId");
        requireNonNull(oid, "oid");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("issueId", issueId)
                .value("name", name)
                .value("oid", oid)
                .value("repositoryId", repositoryId)
                .build();
    }
}
