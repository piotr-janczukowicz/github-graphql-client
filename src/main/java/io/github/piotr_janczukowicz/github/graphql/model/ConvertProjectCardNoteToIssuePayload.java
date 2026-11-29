package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
@Deprecated
public record ConvertProjectCardNoteToIssuePayload(
        @Nullable String body,
        @Nullable String clientMutationId,
        String projectCardId,
        String repositoryId,
        @Nullable String title) {
    public ConvertProjectCardNoteToIssuePayload {
        requireNonNull(projectCardId, "projectCardId");
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("projectCardId", projectCardId)
                .value("repositoryId", repositoryId)
                .value("title", title)
                .build();
    }
}
