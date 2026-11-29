package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateProjectV2IssueFieldPayload(
        @Nullable String clientMutationId, String issueFieldId, String projectId) {
    public CreateProjectV2IssueFieldPayload {
        requireNonNull(issueFieldId, "issueFieldId");
        requireNonNull(projectId, "projectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("issueFieldId", issueFieldId)
                .value("projectId", projectId)
                .build();
    }
}
